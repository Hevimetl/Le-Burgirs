package server;

import server.parser.JsonParser;
import server.servants.ManagerServiceImpl;
import utility.interfaces.AuthenticationService;
import utility.interfaces.CustomerService;
import utility.interfaces.ManagerService;
import utility.objects.Log;
import server.servants.AuthenticationServiceImpl;
import server.servants.CustomerServiceImpl;

import javax.swing.*;
import java.awt.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class Server {
    private static boolean isRunning = false;
    private static JTextArea logArea;
    private static List<Log> logs = new ArrayList<>();
    private static DefaultListModel<String> clientListModel;
    private static JLabel statusLabel;
    private static JLabel uptimeLabel;
    private static long startTime;
    private static Registry registry;
    private static AuthenticationService authService;
    private static CustomerService cusService;
    private static ManagerService managerService;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Server::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Server Control");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1280, 600);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(new Color(30, 30, 30));

        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                stopServer();
                System.exit(0);
            }
        });

        // Create log area
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(new Color(50, 50, 50));
        logArea.setForeground(Color.WHITE);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        JScrollPane logScrollPane = new JScrollPane(logArea);
        frame.add(logScrollPane, BorderLayout.CENTER);

        // Create status panel
        JPanel statusPanel = new JPanel();
        statusPanel.setBackground(new Color(30, 30, 30));
        statusLabel = new JLabel("Status: STOPPED");
        statusLabel.setForeground(Color.RED);
        uptimeLabel = new JLabel("Uptime: 00:00:00");
        uptimeLabel.setForeground(Color.WHITE);
        statusPanel.add(statusLabel);
        statusPanel.add(uptimeLabel);
        frame.add(statusPanel, BorderLayout.NORTH);

        // Create client list panel
        JPanel clientPanel = new JPanel();
        clientPanel.setBackground(new Color(0, 128, 0));
        clientPanel.setLayout(new BorderLayout());
        clientPanel.setBorder(BorderFactory.createTitledBorder("Connected Clients"));
        clientPanel.setPreferredSize(new Dimension(200, 0));
        clientListModel = new DefaultListModel<>();
        JList<String> clientList = new JList<>(clientListModel);
        clientList.setFixedCellWidth(200); // Fixed width for list items
        clientList.setVisibleRowCount(10); // Show 10 rows by default
        clientList.setBackground(new Color(50, 50, 50));
        clientList.setForeground(Color.WHITE);
        clientList.setFont(new Font("Consolas", Font.PLAIN, 14));
        JScrollPane clientScrollPane = new JScrollPane(clientList);
        clientScrollPane.setPreferredSize(new Dimension(200, 400));
        clientPanel.add(clientScrollPane, BorderLayout.CENTER);
        frame.add(clientPanel, BorderLayout.EAST);

        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(30, 30, 30));
        JButton startButton = new JButton("Start Server");
        JButton stopButton = new JButton("Stop Server");
        JButton clearLogsButton = new JButton("Clear Logs");

        startButton.addActionListener(e -> startServer());
        stopButton.addActionListener(e -> stopServer());
        clearLogsButton.addActionListener(e -> clearLogs());

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(clearLogsButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private static void startServer() {
        if (!isRunning) {
            try {
                // Create or reuse RMI registry
                if (registry == null) {
                    registry = LocateRegistry.createRegistry(1099);
                }

                // Create new service instance
                authService = new AuthenticationServiceImpl(clientListModel);
                registry.rebind("auth", authService);

                cusService = new CustomerServiceImpl();
                registry.rebind("customer", cusService);

               managerService = new ManagerServiceImpl();
               registry.rebind("manager", managerService);


                isRunning = true;
                startTime = System.currentTimeMillis();
                statusLabel.setText("Status: RUNNING");
                statusLabel.setForeground(Color.GREEN);
                log("server", "Start", "RMI Server started on port 1099");

                new Thread(Server::updateUptime).start();
            } catch (Exception e) {
                log("server", "Error", "Error starting RMI server: " + e.getMessage());
            }
        } else {
            log("server", "Info", "Server is already running.");
        }
    }

    private static void stopServer() {
        if (isRunning) {
            try {
                if (authService != null) {
                    authService.notifyAllClients();
                }

                if (registry != null) {
                    registry.unbind("auth");
                    registry.unbind("customer");
                    registry.unbind("manager");

                    UnicastRemoteObject.unexportObject(authService, true);
                    UnicastRemoteObject.unexportObject(cusService, true);
                    UnicastRemoteObject.unexportObject(managerService, true);
                    UnicastRemoteObject.unexportObject(registry, true);

                    registry = null;
                    authService = null;
                    cusService = null;
                    managerService = null;
                    clientListModel.clear();
                }

                isRunning = false;
                statusLabel.setText("Status: STOPPED");
                statusLabel.setForeground(Color.RED);
                log("server", "Stop", "RMI Server stopped.");
            } catch (Exception e) {
                log("server", "Error", "Error stopping RMI server: " + e.getMessage());
            }
        } else {
            log("server", "Info", "Server is not running.");
        }
    }


    public static void log(String user, String transaction, String data) {
        Log newLog = new Log(user, transaction, data);
        logs.add(newLog);
        try {
           JsonParser.appendObjectToJson("src/database/logs.json",newLog, Log[].class);
        } catch (Exception e) {
            System.out.println("Error saving log: " + e.getMessage());
        }

        logArea.append(newLog.toString() + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private static void clearLogs() {
        logArea.setText("");
        logs.clear();
        log("server", "Info", "Logs cleared.");
    }

    private static void updateUptime() {
        while (isRunning) {
            long elapsedTime = System.currentTimeMillis() - startTime;
            long seconds = (elapsedTime / 1000) % 60;
            long minutes = (elapsedTime / (1000 * 60)) % 60;
            long hours = (elapsedTime / (1000 * 60 * 60)) % 24;
            uptimeLabel.setText(String.format("Uptime: %02d:%02d:%02d", hours, minutes, seconds));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                log("server", "Error", "Error updating uptime: " + e.getMessage());
            }
        }
    }
}
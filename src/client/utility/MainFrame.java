package client.utility;

import client.customer.controller.CheckoutController;
import client.customer.controller.MenuSelectionController;
import client.customer.controller.OrderHistoryController;
import client.manager.controller.GenerateReportController;
import client.manager.controller.UpdateMenuController;
import client.customer.model.Checkout;
import client.customer.model.OrderHistory;
import client.customer.model.MenuSelection;
import client.manager.model.GenerateReport;
import client.manager.model.UpdateMenu;
import client.customer.view.AboutUsView;
import client.customer.view.CheckoutView;
import client.customer.view.MenuSelectionView;
import client.customer.view.OrderHistoryView;
import client.manager.view.GenerateReportView;
import client.manager.view.UpdateMenuView;
import client.Client;
import client.services.CallbackImpl;
import utility.interfaces.AuthenticationService;
import utility.interfaces.CallbackService;
import utility.interfaces.CustomerService;
import utility.interfaces.ManagerService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.rmi.RemoteException;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private CheckoutController checkoutController;
    private MenuSelectionController menuController;
    private OrderHistoryController orderHistoryController;
    private UpdateMenuController updateMenuController;
    private GenerateReportController generateReportController;

    public MainFrame(String type, Client client, CustomerService cusStub, ManagerService managerStub, String userName, AuthenticationService authService) throws RemoteException {
        this(type, client, cusStub, managerStub, userName, authService, false);
    }

    public MainFrame(String type, Client client, CustomerService cusStub, ManagerService managerStub,
                     String userName, AuthenticationService authService, boolean showcaseMode) throws RemoteException {
        setTitle(type.contains("MANAGER") ? "Manager Dashboard" : "Customer Portal");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);


        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        if (type.contains("CUSTOMER")) {
            setSize(1024, 728);
            AboutUsView aboutUsView = new AboutUsView(this, userName);
            CheckoutView checkoutView = new CheckoutView(this);
            MenuSelectionView menuSelectionView = new MenuSelectionView(this);
            OrderHistoryView orderHistoryView = new OrderHistoryView(this);

            checkoutController = new CheckoutController(checkoutView, new Checkout(cusStub, userName), client);
            menuController = new MenuSelectionController(menuSelectionView, new MenuSelection(cusStub, userName), client);
            orderHistoryController = new OrderHistoryController(orderHistoryView, new OrderHistory(cusStub, userName), client);
            if (!showcaseMode) {
                CallbackService userCallback = new CallbackImpl(userName, checkoutController, menuController, updateMenuController, client);
                managerStub.registerForUpdates(userCallback);
                cusStub.registerForUpdates(userCallback);
                authService.registerForUpdates(userCallback);
            }

            cardPanel.add(menuSelectionView, "Menu Selection");
            cardPanel.add(aboutUsView, "About Us");
            cardPanel.add(checkoutView, "Checkout");
            cardPanel.add(orderHistoryView, "Order History");
        } else if (type.contains("MANAGER")) {
            setSize(1040, 728);
            UpdateMenuView updateMenuView = new UpdateMenuView(this, userName);
            GenerateReportView generateReportView = new GenerateReportView(this);

            updateMenuController = new UpdateMenuController(updateMenuView, new UpdateMenu(managerStub));
            generateReportController = new GenerateReportController(generateReportView, new GenerateReport(managerStub, userName), client);

            CallbackService userCallback = new CallbackImpl(userName, checkoutController, menuController, updateMenuController, client);

            managerStub.registerForUpdates(userCallback);
            cusStub.registerForUpdates(userCallback);
            authService.registerForUpdates(userCallback);
            cardPanel.add(updateMenuView, "Edit Menu");
            cardPanel.add(generateReportView, "Generate Report");
        }

        setLocationRelativeTo(null);
        add(cardPanel);
        setVisible(true);
        setupWindowListener(client);
    }

    private void setupWindowListener(Client client) {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int confirm = JOptionPane.showConfirmDialog(
                        MainFrame.this,
                        "Are you sure you want to exit?",
                        "Exit Confirmation",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    client.performLogout();
                    dispose();
                    client.reopenAuthenticationView();
                }
            }
        });
    }

    public void showCard(String cardName) {
        cardLayout.show(cardPanel, cardName);
        cardPanel.revalidate();
        cardPanel.repaint();
        try {
            if ("Checkout".equals(cardName)) {
                checkoutController.updateView();
                menuController.switchReset();
            } else if ("Order History".equals(cardName)) {
                orderHistoryController.updateView();
            }
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }

    }
}
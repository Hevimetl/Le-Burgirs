package client;

import client.common.controller.AuthenticationController;
import client.common.view.AuthenticationView;
import client.services.ShowcaseCustomerService;
import client.utility.MainFrame;

import javax.swing.*;

import java.awt.*;
import java.rmi.RemoteException;


public class Client {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Client().showAuthentication());
    }

    private void showAuthentication() {
        JFrame frame = new JFrame("Authentication");
        AuthenticationView view = new AuthenticationView();

        new AuthenticationController(view, this);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 630);
        frame.setResizable(false);
        frame.add(view);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void showGuestDashboard() {
        ShowcaseCustomerService showcaseService = new ShowcaseCustomerService();
        SwingUtilities.invokeLater(() -> {
            try {
                new MainFrame("CUSTOMER", this, showcaseService, null, "Guest", null, true);
            } catch (RemoteException exception) {
                JOptionPane.showMessageDialog(null, "Unable to open showcase mode.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public void performLogout() {
    }


    // Reopens the authentication window and ensures no duplicates remain.
    public void reopenAuthenticationView() {
        SwingUtilities.invokeLater(() -> {
            // Dispose current frames to avoid duplicate authentication windows.
            for (Window window : Window.getWindows()) {
                if (window instanceof JFrame) {
                    window.dispose();
                }
            }

            // Reopen the AuthenticationView.
            showAuthentication();
        });
    }
}
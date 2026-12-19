package client.services;

import client.Client; // Add this import
import client.customer.controller.CheckoutController;
import client.customer.controller.MenuSelectionController;
import client.manager.controller.UpdateMenuController;
import utility.interfaces.CallbackService;
import utility.objects.Order;
import utility.objects.Product;

import javax.swing.*;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class CallbackImpl extends UnicastRemoteObject implements CallbackService {
    private final String userName;
    private final Client client; // Add Client reference
    private final CheckoutController checkoutController;
    private final MenuSelectionController menuSelectionController;
    private final UpdateMenuController updateMenuController;

    // Add Client to the constructor
    public CallbackImpl(String userName, CheckoutController checkoutController, MenuSelectionController menuController, UpdateMenuController updateMenuController, Client client) throws RemoteException {
        this.userName = userName;
        this.checkoutController = checkoutController;
        this.menuSelectionController = menuController;
        this.client = client;
        this.updateMenuController = updateMenuController;
    }

    @Override
    public void notifyProductUpdate(List<Product> updatedProducts) throws RemoteException {
        if (menuSelectionController != null) {
            menuSelectionController.loadProducts();
        }
        if (updateMenuController != null) {
            updateMenuController.loadProducts();
        }
    }


    @Override
    public void sendShutdownMessage() throws RemoteException {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(null, "The server is shutting down. Please reconnect later.", "Server Shutdown",
                    JOptionPane.WARNING_MESSAGE);
            client.reopenAuthenticationView();
        });
    }

}


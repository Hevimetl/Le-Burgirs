package client.customer.controller;

import client.Client;
import client.customer.model.Checkout;
import client.customer.view.CheckoutView;
import utility.exceptions.InsufficientAmountException;
import utility.exceptions.ProductNotFoundException;
import utility.objects.Product;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.rmi.RemoteException;

public class CheckoutController {
    private Checkout model;
    private CheckoutView view;
    private Client client;


    public CheckoutController(CheckoutView view, Checkout model, Client client) throws RemoteException {
        this.view = view;
        this.model = model;
        this.client = client;
        updateView();
        attachListeners(); // Attach event listeners for user interactions
    }

    // Set up listeners for checkout and removing orders
    public void attachListeners() {
        view.addCheckOutListener(new CheckOutListener()); // Listener for checkout action
        view.addCartTableMouseListener(new CartTableClickListener());
        view.addRemoveListener(new RemoveOrderListener()); // Listener for order removal
        view.addDeductListener(new DeductProductListener());
        view.addAddListener(new AddProductListener());
    }

    private class CheckOutListener implements ActionListener {
        public synchronized void actionPerformed(ActionEvent e) {
            try {
                model.checkout();
                model.clearCart();
                updateView();
                view.showMessage("Checkout successful! Thank you for your purchase.");

            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }catch (InsufficientAmountException ex){
                view.showErrorDialog(ex.getMessage(), "Quantity Error"); // need to change the message
            }
        }
    }

    private class DeductProductListener implements ActionListener {
        public synchronized void actionPerformed(ActionEvent e) {
            try {
                model.deductProduct(view.getSelectedProduct(), view.getSelectedQuantity());
                updateView();
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }
        }
    }


    private class AddProductListener implements ActionListener {
        public synchronized void actionPerformed(ActionEvent e) {
            try {
                model.addProduct(view.getSelectedProduct(), view.getSelectedQuantity());
                updateView();
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            } catch (InsufficientAmountException exception) {
                view.showErrorDialog(exception.getMessage(), "Quantity Error");
            } catch (ProductNotFoundException exception) {
                view.showErrorDialog("Product not found in inventory","Product Not Found");
            }
        }
    }

    private class CartTableClickListener extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            String selectedProduct = view.getSelectedProduct(); // Get selected product from view
            if (selectedProduct != null) {
                Product product = model.getProductByName(selectedProduct); // Fetch product details
                if (product != null) {
                    view.setProductImage(product.getImage()); // Show product image
                }
            }
        }
    }

    private class RemoveOrderListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                model.removeProduct(view.getSelectedProduct());
                updateView();
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

public void updateView() throws RemoteException {
    view.setUsername(model.getUserName());
    view.setTableModel1(model.getCart()); //Update the Table
    view.setTotalPrice((String.valueOf(model.calculateTotalPrice())));
}

}

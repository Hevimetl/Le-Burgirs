package client.manager.controller;

import client.customer.controller.CheckoutController;
import client.manager.model.UpdateMenu;
import client.manager.view.UpdateMenuView;
import utility.exceptions.ExisitingProductException;
import utility.exceptions.MissingFieldsException;
import utility.exceptions.ProductNotFoundException;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;

public class UpdateMenuController {
    private UpdateMenu model;
    private UpdateMenuView view;

    public UpdateMenuController(UpdateMenuView view, UpdateMenu model){
        this.model = model;
        this.view = view;
        attachListeners();
        updateView();
    }

    // Set up listeners for checkout and removing orders
    public void attachListeners() {
        view.addProductListener(new AddProductListener());
        view.removeProductListener(new RemoveProductListener());
        view.saveChangesListener(new SaveChangesListener());
    }

    private class AddProductListener implements ActionListener {
        public synchronized void actionPerformed(ActionEvent e) {
            try {
                model.addProduct(model.createProduct(view.getAddProductName(), view.getAddProductIMG(), view.addProductPrice(), view.addProductQuantity(), view.getAddProductDescription()));
                updateView();
                view.showMessage("Successfully Added Product: " + view.getAddProductName());
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            } catch (MissingFieldsException ex){
                view.showErrorDialog("A Product may not Have any Missing Fields", "Missing Fields Error");
            } catch (NumberFormatException ex){
                view.showErrorDialog("Price and Quantity may Only be Numerical", "Invalid Input Error");
            } catch (ExisitingProductException ex){
                view.showErrorDialog("Product Already Exists", "Existing Product Error");
            }
        }
    }

    private class SaveChangesListener implements ActionListener {
        public synchronized void actionPerformed(ActionEvent e) {
            try {
                String selectedProduct = view.getSelectedProductName();
                model.updateProduct(model.createProduct(view.getProductInput_edit(), view.getImgPathInput_edit(), view.getPriceInput_edit(), view.getQuantityInput_edit(), view.getDescriptionInput_edit()), selectedProduct);
                updateView();
                view.showMessage("Successfully Modified Product: " + view.getProductInput_edit());
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }catch (MissingFieldsException ex){
                view.showErrorDialog("A Product may not Have any Missing Fields", "Missing Fields Error");
            } catch (NumberFormatException ex){
                view.showErrorDialog("Price and Quantity may Only be Numerical", "Invalid Input Error");
            } catch (ExisitingProductException ex){
                view.showErrorDialog("Product Name Already Exists", "Existing Product Error");
            }
        }
    }

    private class RemoveProductListener implements ActionListener {
        public synchronized void actionPerformed(ActionEvent e) {
            try {
                String removedProduct = view.getSelectedProductName();
                model.removeProduct(view.getSelectedProductName());
                updateView();
                view.showMessage("Successfully Removed Product: " + removedProduct);
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            } catch (ProductNotFoundException ex){
                view.showErrorDialog("Product Not Found", "Missing Product Error");
            }
        }
    }

    // Load products from the server and update the view
    public void loadProducts() throws RemoteException {
        model.getMenuProducts();
        view.updateCartTable(model.getMenuProducts());
    }

    public void updateView(){
        try {
            view.updateCartTable(model.getMenuProducts());
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }


}
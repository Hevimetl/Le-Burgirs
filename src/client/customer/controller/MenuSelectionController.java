package client.customer.controller;

import client.Client;
import client.customer.model.MenuSelection;
import client.customer.view.MenuSelectionView;
import utility.exceptions.InsufficientAmountException;
import utility.objects.Product;

import java.awt.event.ActionEvent;
import java.rmi.RemoteException;
import java.util.List;

public class MenuSelectionController {
    private MenuSelection model;
    private MenuSelectionView view;
    private Client client;

    public MenuSelectionController(MenuSelectionView view, MenuSelection model, Client client) throws RemoteException {
        this.view = view;
        this.model = model;
        this.client = client;

        // Add listeners
        view.addAddToCartListener(this::handleAddToCart);
        view.addResetListener(this::handleResetCart);
        view.addProductSelectionListener(e -> handleProductSelection());
        view.addSearchListener(this :: handleSearch);
        // Load products when the controller is initialized
        loadProducts();
        view.setUsername(model.getUserName());
    }

    // Load products from the server and update the view
    public void loadProducts() throws RemoteException {
        model.requestProductList();
        view.updateProductList(model.getMenuProducts());
    }

    // Handle adding a product to the cart
    private void handleAddToCart(ActionEvent e) {
        try {
            String productName = view.getSelectedProduct(); // Get the selected product name
            int quantity = view.getSelectedQuantity(); // Get the selected quantity from the spinner

            if (productName != null && quantity > 0) {
                Product product = model.getProductByName(productName);
                if (product != null) {
                    // Create a new Product object with the correct constructor parameters
                    Product productWithQuantity = new Product(
                            product.getProductName(),
                            product.getDescription(),
                            product.getPrice(),
                            quantity, // Use the selected quantity from the spinner
                            product.isAvailable(),
                            product.getImage()
                    );

                    // Add the product to the cart
                    model.addProductToCart(productWithQuantity);

                    // Update the cart table in the view
                    view.updateCartTable(model.getSelectedProducts());
                } else {
                    view.showErrorDialog("Product not found.", "Error");
                }
            } else {
                view.showErrorDialog("Please select a product and quantity.", "Error");
            }
        } catch (InsufficientAmountException ex){
            view.showErrorDialog(ex.getMessage(), "Quantity Error");
        }catch (RemoteException ex){
            view.showErrorDialog("Failed to Connect to Server", "Error");
        }

    }

    // Handle resetting the cart
    private void handleResetCart(ActionEvent e) {
        try {
            model.resetCart(); // Reset both local and server-side cart
            view.updateCartTable(model.getSelectedProducts()); // Update the view
        } catch (RemoteException ex) {
            view.showErrorDialog("Failed to reset cart on server.", "Error");
        }
    }

    //Handle Search
    private void handleSearch(ActionEvent e) {
        String query = view.getSearch().trim();
        List<Product> filteredProducts = model.getFilteredProducts(query);
        view.updateProductList(filteredProducts);
    }

    private void handleProductSelection() {
        String selectedProductName = view.getSelectedProduct(); // Get the selected product name
        if (selectedProductName != null && !selectedProductName.isEmpty()) {
            Product product = model.getProductByName(selectedProductName);
            if (product != null) {
                // Update UI with product details
                view.setProductImage(product.getImage());
                view.setProductPrice(product.getPrice());
                view.setProductDescription(product.getDescription());
            } else {
                System.out.println("Product not found in model.");
            }
        }
    }

    //Resets Cart Whenever Switching to Checkout
    public void switchReset(){
        model.resetLocalCart();
        view.updateCartTable(model.getSelectedProducts());
    }
}

package client.customer.model;

import utility.exceptions.InsufficientAmountException;
import utility.interfaces.CustomerService;
import utility.objects.Product;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MenuSelection {
    private final List<Product> selectedProducts = new ArrayList<>();
    private List<Product> menuProducts;
    private CustomerService cusStub;
    private String username;

    public MenuSelection(CustomerService cusStub, String username) {
        this.cusStub = cusStub;
        this.menuProducts = new ArrayList<>();
        this.username = username;
    }

    // This method needs to be shortened, the logic should be in the CustomerService
    public void addProductToCart(Product product) throws InsufficientAmountException, RemoteException {
        int totalQuantityInClientCart = 0;
        for (Product clientCartProduct : selectedProducts) {
            if (clientCartProduct.getProductName().equals(product.getProductName())) {
                totalQuantityInClientCart += clientCartProduct.getQuantity();
            }
        }

        int totalQuantityInCart = totalQuantityInClientCart + product.getQuantity();

        List<Product> availProducts = cusStub.getProducts();
        Product inventoryProduct = null;
        for (Product p : availProducts) {
            if (p.getProductName().equals(product.getProductName())) {
                inventoryProduct = p;
                break;
            }
        }

        if (totalQuantityInCart > inventoryProduct.getQuantity()) {
            int availableStock = inventoryProduct.getQuantity();
            throw new InsufficientAmountException("You are trying to add " + product.getQuantity() + " when you currently have " + totalQuantityInClientCart  +
                    " in your cart. " + "The Available stock is " + availableStock + ". \n                                 You cannot add more than the available stock.");
        }

        boolean productExists = false;
        for (Product clientCartProduct : selectedProducts) {
            if (clientCartProduct.getProductName().equals(product.getProductName())) {
                clientCartProduct.setQuantity(clientCartProduct.getQuantity() + product.getQuantity());
                productExists = true;
                break;
            }
        }

        if (!productExists) {
            selectedProducts.add(product);
        }

        cusStub.addToCart(username, product);
    }

    // Reset the cart
    public void resetCart() throws RemoteException {
        cusStub.removeAllItemsFromCart(username, selectedProducts); // Call the server to reset the cart

        selectedProducts.clear();
    }

    // Get the items in the cart
    public List<Product> getCartItems() throws RemoteException {
        return cusStub.getCart(username);
    }

    // Get the list of menu products
    public List<Product> getMenuProducts() {
        return menuProducts;
    }

    // Set the list of menu products (if needed)
    public void setMenuProducts(List<Product> menuProducts) {
        this.menuProducts = menuProducts;
    }

    // Get a product by name
    public Product getProductByName(String productName) {
        for (Product product : menuProducts) {
            if (product.getProductName().equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null; // Return null if the product is not found
    }

    public void resetLocalCart(){
        selectedProducts.clear();
    }

    public List<Product> getSelectedProducts() {
        return selectedProducts;
    }
    public List<Product> getFilteredProducts(String query) {
        return menuProducts.stream()
                .filter(p -> p.getProductName().toLowerCase().startsWith(query.toLowerCase()))
                .collect(Collectors.toList());
    }



    // Request the product list from the server
    public void requestProductList() throws RemoteException {
            List<Product> products = cusStub.getProducts();
            setMenuProducts(products);
    }
    public String getUserName() {
        return username;
    }
}

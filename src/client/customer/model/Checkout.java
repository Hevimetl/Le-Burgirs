package client.customer.model;

import utility.exceptions.InsufficientAmountException;
import utility.interfaces.CustomerService;
import utility.objects.Order;
import utility.objects.Product;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.List;

public class Checkout implements Serializable {
    private Order order;
    private List<Product> cart;
    private CustomerService cusStub;
    private String userName;


    public Checkout(CustomerService cusStub, String userName) throws RemoteException {
        this.cusStub = cusStub;
        this.userName = userName;
        order = new Order();
        loadProducts();
        order.setUsername(userName);
    }

    public void loadProducts() throws RemoteException {
        cart = cusStub.getCart(userName);
        if (order != null) {
            order.setItems(cart);
        }
    }

    public void deductProduct(String productName, int quantity) throws RemoteException{
        cusStub.deductProductFromCart(userName, productName, quantity);
    }

    public void addProduct(String productName, int quantity) throws RemoteException{
        cusStub.addProductQuantityToCart(userName, productName, quantity);
    }

    public void removeProduct(String productName)throws RemoteException{
            cusStub.removeProductFromCart(productName, userName);
    }

    public List<Product> getCart() throws RemoteException {
        loadProducts();
        return cart;
    }

    public Order getOrder() {
        return order;
    }
    public double calculateTotalPrice() throws RemoteException {
        return cusStub.calculateTotalPrice(cart);
    }

    public void checkout() throws RemoteException, InsufficientAmountException {
        cusStub.checkout(userName, order);
    }

    public Product getProductByName(String productName) {
        for (Product product : cart) {
            if (product.getProductName().equalsIgnoreCase(productName)) {
                return product; // Return the matching product
            }
        }
        return null; // Return null if no product is found
    }

    public void clearCart() {
        cart.clear();
    }

    public void setCart(List<Product> cart) {
        this.cart = cart;
    }

    public String getUserName() {
        return userName;
    }
}
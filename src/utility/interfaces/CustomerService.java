package utility.interfaces;

import utility.objects.Order;
import utility.objects.Product;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface CustomerService extends Remote {
    void addToCart(String username, Product product) throws RemoteException;
    List<Product> getCart(String username) throws RemoteException;
    void checkout(String username, Order order) throws RemoteException;
    List<Product> getProducts() throws RemoteException;
    void registerForUpdates(CallbackService callback) throws RemoteException;
    double calculateTotalPrice(List<Product> products) throws RemoteException;
    List<Order> getOrderHistory(String username) throws RemoteException;
    void removeAllItemsFromCart(String username, List<Product> products) throws RemoteException;
    List<Order> filterOrdersByDate(String fromDateText, String toDateText) throws RemoteException;
    public List<Order> searchOrders(String itemName) throws RemoteException;
    void removeProductFromCart(String productName, String userName) throws RemoteException;
    void deductProductFromCart(String userName, String productName, int quantity) throws RemoteException;
    void addProductQuantityToCart(String userName, String productName, int quantity) throws RemoteException;
    public List<Order> doubleFilterSearch(String query, List<Order> orders) throws RemoteException;
}
package utility.interfaces;

import utility.objects.Order;
import utility.objects.Product;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Date;
import java.util.List;

public interface ManagerService extends Remote {
    void addProduct(Product product) throws RemoteException;
    void removeProduct(String productName) throws RemoteException;
    void editProduct(Product product, String selectedProduct) throws RemoteException;
    List<Product> getProducts() throws RemoteException;
    List<Order> getGenerateReport(String username) throws RemoteException;

    // Order Management
    List<Order> getOrders() throws RemoteException;
    Date getDate(Order order) throws RemoteException;
    List<Order> filterByDate(String fromDateText, String toDateText) throws RemoteException;
    List<Order> filterByProduct(Product product) throws RemoteException;
    List<Order> searchOrders(String itemName) throws RemoteException;
    int computeTotalSales() throws RemoteException;

    void registerForUpdates(CallbackService callback) throws RemoteException;
}
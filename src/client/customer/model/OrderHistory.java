package client.customer.model;

import utility.interfaces.CustomerService;
import utility.objects.Order;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.List;

public class OrderHistory implements Serializable {
    private List<Order> orders;
    String fromDate;
    String toDate;
    String Username;
    private CustomerService cusStub;


    public OrderHistory(CustomerService cusStub, String userName) throws RemoteException {
        this.orders = orders;
        this.cusStub = cusStub;
        this.Username = userName;
        this.orders = cusStub.getOrderHistory(userName);
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public String getUsername() {
        return Username;
    }



    public String getFromDate() {
        return fromDate;
    }

    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    public String getToDate() {
        return toDate;
    }

    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    public List<Order> filterOrdersByDate(String fromDateText, String toDateText) throws RemoteException {
        return cusStub.filterOrdersByDate(fromDateText, toDateText);
    }

    public List<Order> searchOrders(String itemName) throws RemoteException {
        return cusStub.searchOrders(itemName);
    }

    public List<Order> getOrders(String username) throws RemoteException {
        return cusStub.getOrderHistory(username);
    }

    public List<Order> doubleFilter(String query, List<Order> orders) throws RemoteException{
        return cusStub.doubleFilterSearch(query, orders);
    }

}
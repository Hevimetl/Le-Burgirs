package client.manager.model;

import utility.interfaces.ManagerService;
import utility.objects.Order;
import java.rmi.RemoteException;
import java.util.List;

public class GenerateReport {
    private ManagerService managerStub;
    private String username;
    private String fromDate;
    private String toDate;

    // Constructor
    public GenerateReport(ManagerService managerStub, String username) {
        this.managerStub = managerStub;
        this.username = username;
    }

    // Fetch orders by username
    public List<Order> getOrders(String username) throws RemoteException {
        return managerStub.getGenerateReport(username);
    }

    // Filter orders by date range
    public List<Order> filterOrdersByDate(String fromDate, String toDate) throws RemoteException {
        return managerStub.filterByDate(fromDate, toDate);
    }

    // Filter orders first by username, then by date range
    public List<Order> filterOrdersByDateRange(String username, String fromDate, String toDate) throws RemoteException {
        List<Order> userOrders = managerStub.getGenerateReport(username);
        return managerStub.filterByDate(fromDate, toDate); // Calls filter method
    }

    // Getters and setters for fields
    public String getUsername() {
        return username;
    }

    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    public String getFromDate() {
        return fromDate;
    }

    public String getToDate() {
        return toDate;
    }
}

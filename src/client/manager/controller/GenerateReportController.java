package client.manager.controller;

import client.Client;
import client.manager.model.GenerateReport;
import client.manager.view.GenerateReportView;
import utility.objects.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;
import java.util.List;

public class GenerateReportController {
    private final GenerateReport model;
    private GenerateReportView generateReportView;
    private Client client;

    public GenerateReportController(GenerateReportView generateReportView, GenerateReport model, Client client) {
        this.generateReportView = generateReportView;
        this.model = model;
        this.client = client;

        try {
            updateView();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        attachListeners();
    }

    public void attachListeners() {
        generateReportView.filterDisplayListener(new FilterDisplayListener());
        generateReportView.searchButtonListener(new SearchButtonListener());
        generateReportView.ResetButtonListener(new ResetButtonListener());
    }

    private class FilterDisplayListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.setFromDate(generateReportView.getFromTextField().getText());
            model.setToDate(generateReportView.getToTextField().getText());

            if (model.getFromDate().isEmpty() || model.getToDate().isEmpty()) {
                JOptionPane.showMessageDialog(generateReportView, "Please enter both From and To dates.");
                return;
            }

            List<Order> filteredOrders = null;
            try {
                filteredOrders = model.filterOrdersByDate(model.getFromDate(), model.getToDate());
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }

            generateReportView.updateTable(filteredOrders, true); // Include username in the table

        }
    }

    private class SearchButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String searchQuery = generateReportView.getSearchBar().getText().trim();
            String fromDate = generateReportView.getFromTextField().getText().trim();
            String toDate = generateReportView.getToTextField().getText().trim();

            List<Order> filteredOrders = null;
            boolean includeUsername = true; // Always include username in table


            try {
                if (!searchQuery.isEmpty() && !fromDate.isEmpty() && !toDate.isEmpty()) {
                    // Search by username first, then filter by date range
                    filteredOrders = model.filterOrdersByDateRange(searchQuery, fromDate, toDate);
                    includeUsername = true; // Show username in table
                } else if (!searchQuery.isEmpty()) {
                    // Search only by username
                    filteredOrders = model.getOrders(searchQuery);
                    includeUsername = true; // Show username in table
                } else if (!fromDate.isEmpty() && !toDate.isEmpty()) {
                    // Search only by date range
                    filteredOrders = model.filterOrdersByDate(fromDate, toDate);
                } else {
                    JOptionPane.showMessageDialog(generateReportView, "Please enter a username or date range to search.");
                    return;
                }
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }

            // Update table, include username if a username search was performed
            generateReportView.updateTable(filteredOrders, includeUsername);
        }
    }



    private class ResetButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            generateReportView.getFromTextField().setText("");
            generateReportView.getToTextField().setText("");
            generateReportView.getSearchBar().setText("");
            generateReportView.getTotalRevenueOutput().setText("");

            try {
                updateView(); // Reload all order history when reset is clicked
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    public void updateView() throws RemoteException {
        List<Order> orders = model.getOrders(""); // Fetch all orders without filtering by username
        generateReportView.updateTable(orders, true); // Ensure usernames are displayed from the start


    }


}

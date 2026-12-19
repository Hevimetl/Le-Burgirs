package client.customer.controller;

import client.Client;
import client.customer.model.OrderHistory;
import client.customer.view.OrderHistoryView;
import utility.objects.Order;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;
import java.util.List;

public class OrderHistoryController {
    private OrderHistory model;
    private OrderHistoryView orderHistoryView;
    private Client client;
    boolean isSearching;

    public OrderHistoryController(OrderHistoryView orderHistoryView, OrderHistory model,  Client client)  {
        this.model = model;
        this.orderHistoryView = orderHistoryView;
        this.client = client;
        orderHistoryView.setUsername(model.getUsername());

        try {
            updateView();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        attachListeners();
    }

    public void attachListeners() {
        orderHistoryView.filterDisplayListener(new FilterDisplayListener(orderHistoryView));
        orderHistoryView.searchButtonListener(new SearchButtonListener(orderHistoryView));
    }

    private class FilterDisplayListener implements ActionListener {
        private OrderHistoryView orderHistoryView;

        public FilterDisplayListener(OrderHistoryView orderHistoryView) {
            this.orderHistoryView = orderHistoryView;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            model.setFromDate(orderHistoryView.getFromTextField().getText().trim());
            model.setToDate(orderHistoryView.getToTextField().getText().trim());

            List<Order> ordersToDisplay;

            try {
                if (model.getFromDate().isEmpty() && model.getToDate().isEmpty()) {
                    orderHistoryView.showErrorDialog("There are no inputs for both filter dates. Please input from both text fields.", "Missing Input");
                    ordersToDisplay = model.getOrders(model.getUsername());
                } else if (model.getFromDate().isEmpty() || model.getToDate().isEmpty()) {
                    orderHistoryView.showErrorDialog("Please enter both From and To dates", "Missing Input");
                    return;
                } else {
                    ordersToDisplay = model.filterOrdersByDate(model.getFromDate(), model.getToDate());
                }
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }

            orderHistoryView.updateTable(ordersToDisplay);
        }
    }

    private class SearchButtonListener implements ActionListener {
        private OrderHistoryView orderHistoryView;

        public SearchButtonListener(OrderHistoryView orderHistoryView) {
            this.orderHistoryView = orderHistoryView;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String searchQuery = orderHistoryView.getSearchBar().getText().trim();
            String fromDate = orderHistoryView.getFromTextField().getText().trim();
            String toDate = orderHistoryView.getToTextField().getText().trim();

            List<Order> ordersToDisplay;

            if (searchQuery.isEmpty()) {
                try {
                    orderHistoryView.showErrorDialog("Please enter a search query.", "Missing Query");
                    ordersToDisplay = model.getOrders(model.getUsername());
                } catch (RemoteException ex) {
                    throw new RuntimeException(ex);
                }
            }

            List<Order> filteredOrders;
            try {

                if (!fromDate.isEmpty() && !toDate.isEmpty()) {
                    filteredOrders = model.filterOrdersByDate(fromDate, toDate);
                } else {

                    filteredOrders = model.getOrders(model.getUsername());
                }

                // Now apply search filtering on the filtered orders
                List<Order> searchResults = model.doubleFilter(searchQuery, filteredOrders);
                orderHistoryView.updateTable(searchResults);

                isSearching = true;
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    public void updateView() throws RemoteException {
        model.setOrders(model.getOrders(model.getUsername()));
        orderHistoryView.setUsername(model.getUsername());

        model.setOrders(model.getOrders(model.getUsername()));
        String fromDate = model.getFromDate();
        String toDate = model.getToDate();

        List<Order> filteredOrders = model.filterOrdersByDate(fromDate, toDate);
        orderHistoryView.updateTable(filteredOrders);
    }

}
package server.servants;

import server.parser.JsonParser;
import utility.exceptions.ExisitingProductException;
import utility.exceptions.MissingFieldsException;
import utility.exceptions.ProductNotFoundException;
import utility.interfaces.CallbackService;
import utility.interfaces.ManagerService;
import utility.objects.Order;
import utility.objects.Product;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ManagerServiceImpl extends UnicastRemoteObject implements ManagerService {
    private final List<CallbackService> clients = new CopyOnWriteArrayList<>();
    private List<Product> products;
    private final List<Order> orders;

    public ManagerServiceImpl() throws RemoteException {
        this.products = loadProductsFromFile();
        this.orders = loadOrdersFromFile();
    }

    @Override

    public List<Order> getGenerateReport(String username) throws RemoteException {
        List<Order> allOrders = JsonParser.readObjectsFromJson("src/database/orderHistory.json", Order[].class);
        List<Order> userOrders = new ArrayList<>();

        if (allOrders != null) {
            for (Order order : allOrders) {
                if (username.isEmpty() || username.equals(order.getUsername())) {
                    userOrders.add(order);
                }
            }
        }
        return userOrders;
    }


    @Override
    public void addProduct(Product product) throws RemoteException {
        products = loadProductsFromFile();
        if (product == null ||
                product.getProductName() == null || product.getProductName().trim().isEmpty() ||
                product.getDescription() == null || product.getDescription().trim().isEmpty() ||
                product.getPrice() <= 0 ||
                product.getQuantity() <= 0 ||
                product.getImage() == null || product.getImage().trim().isEmpty()) {
            throw new MissingFieldsException();
        }

        // Check if a product with the same name already exists
        for (Product p : products) {
            if (p.getProductName().equalsIgnoreCase(product.getProductName())) {
                throw new ExisitingProductException();
            }
        }

        products.add(product);
        saveProductsToFile();
        broadcastProduct();
    }

    @Override
    public void removeProduct(String productName) throws RemoteException {
        products = loadProductsFromFile();

        if (productName == null || productName.trim().isEmpty()) {
            throw new MissingFieldsException();
        }

        boolean removed = products.removeIf(p -> p.getProductName().equalsIgnoreCase(productName));

        if (!removed) {
            throw new ProductNotFoundException();
        }

        saveProductsToFile();
        broadcastProduct();
    }

    @Override
    public void editProduct(Product product, String selectedProduct) throws RemoteException {
        products = loadProductsFromFile();

        // Validate the updated product fields
        if (product == null ||
                product.getProductName() == null || product.getProductName().trim().isEmpty() ||
                product.getDescription() == null || product.getDescription().trim().isEmpty() ||
                product.getPrice() <= 0 ||
                product.getQuantity() <= 0 ||
                product.getImage() == null || product.getImage().trim().isEmpty()) {
            throw new MissingFieldsException();
        }

        // If the new product name differs from the original (selectedProduct),
        // check if the new name already exists in the database.
        if (!product.getProductName().equalsIgnoreCase(selectedProduct)) {
            for (Product p : products) {
                if (p.getProductName().equalsIgnoreCase(product.getProductName())) {
                    throw new ExisitingProductException();
                }
            }
        }

        boolean found = false;

        // Find the product using the old name (selectedProduct)
        for (Product p : products) {
            if (p.getProductName().equalsIgnoreCase(selectedProduct)) {
                // Update fields, including the name
                p.setProductName(product.getProductName());
                p.setDescription(product.getDescription());
                p.setPrice(product.getPrice());
                p.setQuantity(product.getQuantity());
                p.setImage(product.getImage());
                p.setAvailable(product.isAvailable());
                found = true;
                break;
            }
        }

        if (!found) {
            throw new ProductNotFoundException();
        }

        saveProductsToFile();
        broadcastProduct();
    }


    @Override
    public List<Product> getProducts() throws RemoteException {
        return JsonParser.readObjectsFromJson("src/database/products.json", Product[].class);
    }

    @Override
    public List<Order> getOrders() throws RemoteException {
        return orders;
    }

    @Override
    public Date getDate(Order order) throws RemoteException {
        return order.getParsedDate(); // FIXED: Convert String date to Date
    }

    @Override
    public List<Order> filterByDate(String fromDateText, String toDateText) throws RemoteException {
        List<Order> filteredOrders = new ArrayList<>();

        // Load all orders from JSON
        List<Order> orders = JsonParser.readObjectsFromJson("src/database/orderHistory.json", Order[].class);
        if (orders == null) {
            return filteredOrders; // Return empty if no orders
        }

        for (Order order : orders) {
            String orderDate = order.getDate();

            // Always include orders with no date
            if (orderDate == null || orderDate.isEmpty()) {
                filteredOrders.add(order);
                continue;
            }

            boolean withinRange = true;

            // Only filter those with dates
            if (fromDateText != null && !fromDateText.isEmpty() && orderDate.compareTo(fromDateText) < 0) {
                withinRange = false;
            }

            if (toDateText != null && !toDateText.isEmpty() && orderDate.compareTo(toDateText) > 0) {
                withinRange = false;
            }

            if (withinRange) {
                filteredOrders.add(order);
            }
        }

        return filteredOrders;
    }

    public List<Order> searchOrders(String itemName) throws RemoteException {
        List<Order> searchedOrders = new ArrayList<>();
        List<Order> orders = JsonParser.readObjectsFromJson("src/database/orderHistory.json", Order[].class);

        for (Order order : orders) {
            for (Product product : order.getProduct()) {
                if (product.getProductName().toLowerCase().contains(itemName.toLowerCase())) {
                    searchedOrders.add(order);
                }
            }
        }
        return searchedOrders;
    }

    @Override
    public List<Order> filterByProduct(Product product) throws RemoteException {
        return orders.stream()
                .filter(order -> order.getItems().contains(product)) // FIXED getProducts() to getItems()
                .toList();
    }


    @Override
    public int computeTotalSales() throws RemoteException {
        return orders.size();
    }

    @Override
    public void registerForUpdates(CallbackService callback) throws RemoteException {
        clients.add(callback);
    }

    private List<Product> loadProductsFromFile() {
        return JsonParser.readObjectsFromJson("src/database/products.json", Product[].class);
    }

    private void saveProductsToFile() {
        JsonParser.writeObjectsToJson("src/database/products.json", products, Product[].class);
    }

    private List<Order> loadOrdersFromFile() {
        return JsonParser.readObjectsFromJson("src/database/orders.json", Order[].class);
    }

    public void broadcastProduct() throws RemoteException {
        List<CallbackService> toRemove = new ArrayList<>();

        for (CallbackService callback : clients) {
            try {
                callback.notifyProductUpdate(loadProductsFromFile());
            } catch (RemoteException e) {
                toRemove.add(callback);
            }
        }

        // Remove unresponsive clients after iteration
        clients.removeAll(toRemove);
    }

}
package server.servants;

import server.Server;
import utility.exceptions.InsufficientAmountException;
import utility.exceptions.ProductNotFoundException;
import utility.interfaces.CallbackService;
import utility.interfaces.CustomerService;
import utility.objects.Cart;
import utility.objects.Order;
import utility.objects.Product;
import server.parser.JsonParser;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class CustomerServiceImpl extends UnicastRemoteObject implements CustomerService {
    private Map<String, Cart> activeCarts = new ConcurrentHashMap<>();
    private final List<CallbackService> clients = new CopyOnWriteArrayList<>();
    private int customerCounter = 1;

    public CustomerServiceImpl() throws RemoteException {
        activeCarts = loadCart();
    }

    @Override
    public synchronized void addToCart(String username, Product product) throws RemoteException, InsufficientAmountException {
        Cart cart = activeCarts.computeIfAbsent(username, Cart::new);

        // Load available products from inventory
        List<Product> availProducts = JsonParser.readObjectsFromJson("src/database/products.json", Product[].class);
        Product inventoryProduct = null;

        // Find the product in the inventory
        for (Product p : availProducts) {
            if (p.getProductName().equalsIgnoreCase(product.getProductName())) {
                inventoryProduct = p;
                break;
            }
        }

        if (inventoryProduct == null) {
            throw new RemoteException("Product not found in inventory.");
        }

        // Calculate existing quantity in the user's cart
        int existingQuantityInCart = cart.getItems().stream()
                .filter(p -> p.getProductName().equalsIgnoreCase(product.getProductName()))
                .mapToInt(Product::getQuantity)
                .sum();

        // Calculate total quantity after adding the new product
        int totalQuantityAfterAdding = existingQuantityInCart + product.getQuantity();

        // Check if the total quantity exceeds available stock
        if (totalQuantityAfterAdding > inventoryProduct.getQuantity()) {
            int availableStock = inventoryProduct.getQuantity();
            throw new InsufficientAmountException("You are trying to add " + product.getQuantity() + " when you currently have " + existingQuantityInCart  +
                    " in your cart. " + "The Available stock is " + availableStock + ". \n                                 You cannot add more than the available stock.");
        }

        // Update or add product in the cart
        boolean productExists = false;
        for (Product cartProduct : cart.getItems()) {
            if (cartProduct.getProductName().equalsIgnoreCase(product.getProductName())) {
                // Update the quantity if the product already exists
                cartProduct.setQuantity(totalQuantityAfterAdding);
                productExists = true;
                break;
            }
        }

        if (!productExists) {
            // Add the product if it doesn't exist in the cart
            cart.addItem(product);
        }

        // Update the JSON file
        JsonParser.writeObjectsToJson("src/database/cart.json", new ArrayList<>(activeCarts.values()), Cart[].class);
        Server.log(username, "Add Product", " items added from it's cart " + product.getProductName() + product.getQuantity());
    }

    @Override
    public List<Product> getCart(String username) throws RemoteException {
        activeCarts = loadCart();
        Cart cart = activeCarts.get(username);
        return (cart != null) ? cart.getItems() : new ArrayList<>();
    }

    @Override
    public void removeAllItemsFromCart(String username, List<Product> products) throws RemoteException {
        // Load the current cart for the user
        Cart cart = activeCarts.get(username);
        if (cart != null) {
            // Load the current inventory
            List<Product> inventoryProducts = JsonParser.readObjectsFromJson("src/database/products.json", Product[].class);

            // Iterate through the products to be removed
            for (Product productToRemove : products) {
                // Find the product in the user's cart
                for (Product cartProduct : cart.getItems()) {
                    if (cartProduct.getProductName().equalsIgnoreCase(productToRemove.getProductName())) {
                        // Deduct the quantity from the inventory
                        for (Product inventoryProduct : inventoryProducts) {
                            if (inventoryProduct.getProductName().equalsIgnoreCase(cartProduct.getProductName())) {
                                inventoryProduct.setQuantity(inventoryProduct.getQuantity() + cartProduct.getQuantity()); // Add back to inventory
                                break;
                            }
                        }
                        // Remove the product from the cart
                        cart.removeItem(cartProduct); // Assuming you have a method to remove items from the cart
                        break; // Exit the loop once the product is found and removed
                    }
                }
            }

            // Update the JSON file with the modified cart
            JsonParser.writeObjectsToJson("src/database/cart.json", new ArrayList<>(activeCarts.values()), Cart[].class);
            // Update the inventory JSON file
            JsonParser.writeObjectsToJson("src/database/products.json", inventoryProducts, Product[].class);
            System.out.println("All items removed from cart for user: " + username);
            Server.log(username, "Remove", "All items been removed from it's cart " + products);
        } else {
            System.out.println("No cart found for user: " + username);
        }
    }

    @Override
    public void removeProductFromCart(String productName, String userName) throws RemoteException {
        JsonParser.removeProductFromCart("src/database/cart.json", userName, productName);
    }

    @Override
    public void deductProductFromCart(String username, String productName, int quantity) throws RemoteException {
        // Load the cart from JSON
        activeCarts = loadCart();
        Cart cart = activeCarts.get(username);

        if (cart != null) {
            List<Product> items = cart.getItems();

            for (Product item : items) {
                if (item.getProductName().equalsIgnoreCase(productName)) {
                    item.setQuantity(Math.max(item.getQuantity() - quantity, 0)); // Deduct directly

                    // Update the JSON file using modifyCartQuantity
                    JsonParser.modifyCartQuantity("src/database/cart.json", username, item);
                    return;
                }
            }
        }
        //Server.log(userName, "Add", " " + userName + "added " + productName + " | Quantity: " + quantity);
        Server.log(username, "Deduct", " Items deducted from it's cart " + productName + quantity);
    }

    @Override
    public void addProductQuantityToCart(String userName, String productName, int quantity) throws RemoteException, ProductNotFoundException, InsufficientAmountException {
        // Load the cart from JSON
        activeCarts = loadCart();
        Cart cart = activeCarts.get(userName);

        if (cart != null) {
            List<Product> items = cart.getItems();
            Product inventoryProduct = null;

            // Find the product in the inventory
            List<Product> availProducts = JsonParser.readObjectsFromJson("src/database/products.json", Product[].class);
            for (Product p : availProducts) {
                if (p.getProductName().equalsIgnoreCase(productName)) {
                    inventoryProduct = p;
                    break;
                }
            }

            if (inventoryProduct == null) {
                throw new ProductNotFoundException();
            }

            Product cartProduct = items.stream()
                    .filter(p -> p.getProductName().equalsIgnoreCase(productName))
                    .findFirst()
                    .orElse(null);

            if (cartProduct != null) {
                int totalQuantityAfterAdding = cartProduct.getQuantity() + quantity;

                if (totalQuantityAfterAdding > inventoryProduct.getQuantity()) {
                    throw new InsufficientAmountException("Cannot add more than available stock. Available: " + inventoryProduct.getQuantity());

                }

                cartProduct.setQuantity(totalQuantityAfterAdding);

                JsonParser.modifyCartQuantity("src/database/cart.json", userName, cartProduct);
            } else {
                throw new ProductNotFoundException();
            }
        }
        Server.log(userName, "Add", " " + userName + "added " + productName + " | Quantity: " + quantity);
    }


    @Override
    public synchronized void checkout(String username, Order order) throws RemoteException {
        // Retrieve existing order history
        List<Order> orderHistory = JsonParser.readObjectsFromJson("src/database/orderHistory.json", Order[].class);

        // Determine new order ID
        int newOrderId = orderHistory.isEmpty() ? 1 : orderHistory.get(orderHistory.size() - 1).getOrderId() + 1;
        order.setOrderId(newOrderId);

        // Assign customer number and increment counter
        order.setCustomerNumber(customerCounter++);

        // Update product quantities**
        List<Product> products = JsonParser.readObjectsFromJson("src/database/products.json", Product[].class);

        // *Stock validation - check if all items are available*
        for (Product item : order.getItems()) {
            Product product = products.stream()
                    .filter(p -> p.getProductName().equalsIgnoreCase(item.getProductName()))
                    .findFirst()
                    .orElse(null);

            if (product == null || product.getQuantity() < item.getQuantity()) {
                throw new InsufficientAmountException("Insufficient stock for product '" + item.getProductName() +
                        "'. Requested: " + item.getQuantity() + ", Available: " + product.getQuantity() + ".");
            }
        }
        for (Product item : order.getItems()) {
            for (Product product : products) {
                if (product.getProductName().equalsIgnoreCase(item.getProductName())) {
                    product.setQuantity(Math.max(0, product.getQuantity() - item.getQuantity())); // Prevent negative stock
                    break;
                }
            }
        }
        JsonParser.writeObjectsToJson("src/database/products.json", products, Product[].class);

        // *Remove user's cart after checkout*
        activeCarts.remove(username);
        JsonParser.writeObjectsToJson("src/database/cart.json", new ArrayList<>(activeCarts.values()), Cart[].class);

        // Set total price
        order.setTotalPrice(calculateTotalPrice(order.getItems()));

        //Sets the Date
        order.setCurrentDate();

        // Save the order to history
        JsonParser.appendObjectToJson("src/database/orderHistory.json", order, Order[].class);

        // Notify listeners
        broadcast();
        Server.log(username, "Checkout", " " + username + "checkout " + order.getProduct() + order.getTotalPrice());
    }


    @Override
    public List<Product> getProducts() throws RemoteException {
        return loadProducts(); // Load products from the JSON file
    }

    @Override
    public void registerForUpdates(CallbackService callback) throws RemoteException {
        clients.add(callback);
    }

    private List<Product> loadProducts() {
        return JsonParser.readObjectsFromJson("src/database/products.json", Product[].class);
    }

    private Map<String, Cart> loadCart() {
        List<Cart> cartList = JsonParser.readObjectsFromJson("src/database/cart.json", Cart[].class);
        Map<String, Cart> cartMap = new HashMap<>();
        for (Cart cart : cartList) {
            cartMap.put(cart.getUsername(), cart);
        }
        return cartMap;
    }

    @Override
    public double calculateTotalPrice(List<Product> products) {
        double total = 0.0;
        for (Product product : products) {
            total += product.getQuantity() * product.getPrice();
        }
        return total;
    }

    @Override
    public List<Order> getOrderHistory(String username) throws RemoteException {
        List<Order> allOrders = JsonParser.readObjectsFromJson("src/database/orderHistory.json", Order[].class);
        List<Order> userOrders = new ArrayList<>();

        if (allOrders != null) {
            for (Order order : allOrders) {
                if (username.equals(order.getUsername())) {
                    userOrders.add(order);
                }
            }
        }
        return userOrders;
    }
    public void broadcast() throws RemoteException {
        List<CallbackService> toRemove = new ArrayList<>();

        for (CallbackService callback : clients) {
            try {
                callback.notifyProductUpdate(loadProducts());
            } catch (RemoteException e) {
                toRemove.add(callback);
            }
        }

        // Remove unresponsive clients after iteration
        clients.removeAll(toRemove);
    }
    public List<Order> filterOrdersByDate(String fromDateText, String toDateText) {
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

    public List<Order> doubleFilterSearch(String query, List<Order> orders) throws RemoteException {
        List<Order> filteredList = new java.util.ArrayList<>();
        for (Order order : orders) {
            String items = order.getItems().toString();
            if (items != null && items.toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(order);
            }
        }
        return filteredList;
    }
}
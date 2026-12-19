package client.services;

import utility.interfaces.CallbackService;
import utility.interfaces.CustomerService;
import utility.objects.Order;
import utility.objects.Product;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ShowcaseCustomerService implements CustomerService {
    private final List<Product> products = new ArrayList<>();
    private final List<Product> cart = new ArrayList<>();

    public ShowcaseCustomerService() {
        products.add(new Product("Chickenjoy", "Crispy and juicy fried chicken", 89, 9, true,
                "src/images/products/1pc-Chickenjoy-Solo.png"));
        products.add(new Product("Yumburger", "Classic burger with special dressing", 45, 10, true,
                "src/images/products/Yumburger-Solo.png"));
        products.add(new Product("Jolly Hotdog", "Hotdog sandwich with cheese and special sauce", 70, 7, true,
                "src/images/products/jolly-hotdog.png"));
        products.add(new Product("Peach Mango Pie", "Fried pie with peach and mango filling", 45, 17, true,
                "src/images/products/Peach-Mango-Pie.png"));
        products.add(new Product("Jolly Crispy Fries", "Golden crispy fries with tasty seasoning", 65, 15, true,
                "src/images/products/fries.png"));
        products.add(new Product("Jolly Float", "Coca-Cola float with vanilla ice cream", 50, 9, true,
                "src/images/products/float.png"));
    }

    @Override
    public void addToCart(String username, Product product) throws RemoteException {
        Product existing = cart.stream()
                .filter(item -> item.getProductName().equals(product.getProductName()))
                .findFirst()
                .orElse(null);
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + product.getQuantity());
        } else {
            cart.add(new Product(product.getProductName(), product.getDescription(), product.getPrice(),
                    product.getQuantity(), product.isAvailable(), product.getImage()));
        }
    }

    @Override
    public List<Product> getCart(String username) throws RemoteException {
        return cart.stream().map(this::copy).collect(Collectors.toList());
    }

    @Override
    public void checkout(String username, Order order) throws RemoteException {
        cart.clear();
    }

    @Override
    public List<Product> getProducts() throws RemoteException {
        return products.stream().map(this::copy).collect(Collectors.toList());
    }

    @Override
    public void registerForUpdates(CallbackService callback) throws RemoteException {
    }

    @Override
    public double calculateTotalPrice(List<Product> products) throws RemoteException {
        return products.stream().mapToDouble(product -> product.getPrice() * product.getQuantity()).sum();
    }

    @Override
    public List<Order> getOrderHistory(String username) throws RemoteException {
        return new ArrayList<>();
    }

    @Override
    public void removeAllItemsFromCart(String username, List<Product> products) throws RemoteException {
        cart.clear();
    }

    @Override
    public List<Order> filterOrdersByDate(String fromDateText, String toDateText) throws RemoteException {
        return new ArrayList<>();
    }

    @Override
    public List<Order> searchOrders(String itemName) throws RemoteException {
        return new ArrayList<>();
    }

    @Override
    public void removeProductFromCart(String productName, String userName) throws RemoteException {
        cart.removeIf(product -> product.getProductName().equalsIgnoreCase(productName));
    }

    @Override
    public void deductProductFromCart(String userName, String productName, int quantity) throws RemoteException {
        cart.stream().filter(product -> product.getProductName().equalsIgnoreCase(productName)).findFirst()
                .ifPresent(product -> {
                    int remaining = product.getQuantity() - quantity;
                    if (remaining > 0) {
                        product.setQuantity(remaining);
                    } else {
                        cart.remove(product);
                    }
                });
    }

    @Override
    public void addProductQuantityToCart(String userName, String productName, int quantity) throws RemoteException {
        cart.stream().filter(product -> product.getProductName().equalsIgnoreCase(productName)).findFirst()
                .ifPresent(product -> product.setQuantity(product.getQuantity() + quantity));
    }

    @Override
    public List<Order> doubleFilterSearch(String query, List<Order> orders) throws RemoteException {
        return new ArrayList<>();
    }

    private Product copy(Product product) {
        return new Product(product.getProductName(), product.getDescription(), product.getPrice(),
                product.getQuantity(), product.isAvailable(), product.getImage());
    }
}

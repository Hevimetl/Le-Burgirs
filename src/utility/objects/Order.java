package utility.objects;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order implements Serializable {
    private int orderId;
    private List<Product> items;
    private int customerNumber;
    private double totalPrice;
    private String username;
    private String date; // Stored as a String

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); // Date format

    public Order() {
        items = new ArrayList<>();
    }

    public Order(int orderId, List<Product> items, int customerNumber, String username, String date) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item.");
        }
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty.");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }

        this.orderId = orderId;
        this.items = new ArrayList<>(items);
        this.customerNumber = customerNumber;
        this.username = username;
        this.date = date;
        this.totalPrice = formatToTwoDecimalPlaces(calculateTotalPrice());
    }

    private double formatToTwoDecimalPlaces(double value) {
        DecimalFormat df = new DecimalFormat("#.##");
        return Double.parseDouble(df.format(value));
    }

    private double calculateTotalPrice() {
        return items.stream().mapToDouble(Product::getPrice).sum();
    }

    public List<Product> getItems() {
        return new ArrayList<>(items);
    }

    public int getOrderId() {
        return orderId;
    }

    public int getCustomerNumber() {
        return customerNumber;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getUsername() {
        return username;
    }

    public String getDate() {
        return date;
    }

    /**
     * Converts the stored String date to a Date object.
     */
    public Date getParsedDate() {
        try {
            return dateFormat.parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return null; // Handle parsing errors gracefully
        }
    }

    public String formattedDate() {
        try {
            Date parsedDate = dateFormat.parse(date);
            return dateFormat.format(parsedDate);
        } catch (ParseException e) {
            e.printStackTrace();
            return date; // Return original if parsing fails
        }
    }

    public void setItems(List<Product> items) {
        this.items = items;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setCustomerNumber(int customerNumber) {
        this.customerNumber = customerNumber;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setCurrentDate() {
        this.date = dateFormat.format(new Date()); // Set current date in YYYY-MM-DD format
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", items=" + items +
                ", customerNumber=" + customerNumber +
                ", totalPrice=" + totalPrice +
                ", username='" + username + '\'' +
                ", date='" + date + '\'' +
                '}';
    }

    public List<Product> getProduct(){
        return items;
    }
    public void removeItem(Product product) {
        items.remove(product);
        totalPrice = calculateTotalPrice();
    }
}
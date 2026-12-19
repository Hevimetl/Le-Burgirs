package utility.objects;

import java.io.Serializable;

public class Product implements Serializable {
    private String productName;
    private String description;
    private double price;
    private int quantity;
    private boolean isAvailable;
    private String image;

    public Product(){

    }

    public Product(String productName, String description, double price, int quantity, boolean isAvailable, String image) {
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.isAvailable = isAvailable;
        this.image = image;
    }



    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return productName + " - " + description + " | Price: $" + price + " | Quantity: " + quantity + " | Available: " + (isAvailable ? "Yes" : "No");
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return productName.equals(product.productName); // Compare by name (or another unique attribute)
    }

    @Override
    public int hashCode() {
        return productName.hashCode(); // Hash based on product name
    }
}

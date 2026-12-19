package utility.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Cart implements Serializable {
    private String username;  // Bind cart to a specific user
    private List<Product> items;

    public Cart(String username) {
        this.username = username;
        this.items = new ArrayList<>();
    }

    public void addItem(Product product) {
        if (product != null) {
            items.add(product);
        } else {
            throw new IllegalArgumentException("Product cannot be null.");
        }
    }

    public String getUsername() {
        return username;
    }

    public List<Product> getItems() {
        return new ArrayList<>(items);
    }

    public void removeItem(Product product) {
        items.removeIf(cartProduct -> cartProduct.getProductName().equalsIgnoreCase(product.getProductName()));
    }


}
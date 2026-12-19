package client.manager.model;
import utility.interfaces.ManagerService;
import utility.objects.Product;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

public class UpdateMenu {
    private List<Product> menuProducts;
    private ManagerService manStub;

    public UpdateMenu(ManagerService manStub){
        this.menuProducts = new ArrayList<>();
        this.manStub = manStub;
    }


    public void setMenuProducts(List<Product> menuProducts) {
        this.menuProducts = menuProducts;
    }

    public List<Product> getMenuProducts() throws RemoteException {
        menuProducts = loadMenuProducts();
        return menuProducts;
    }

    public List<Product> loadMenuProducts() throws RemoteException {
        return manStub.getProducts();
    }

    public Product createProduct(String productName, String imgPath, double price, int quantity, String description) throws RemoteException{
        return new Product(productName, description, price, quantity, true, imgPath);
    }


    public Product getProductByName(String productName) {
        for (Product product : menuProducts) {
            if (product.getProductName().equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null;
    }


    public void addProduct(Product newProduct) throws RemoteException {
        manStub.addProduct(newProduct);
    }

    public void removeProduct(String removedProduct) throws RemoteException{
        manStub.removeProduct(removedProduct);
    }

    public void updateProduct(Product updatedProduct, String selectedProduct) throws RemoteException{
        manStub.editProduct(updatedProduct, selectedProduct);
    }




}
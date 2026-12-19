package server.parser;

import com.google.gson.*;
import utility.objects.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class JsonParser {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static <T> void writeObjectsToJson(String jsonFilePath, List<T> data, Class<T[]> classArrayType) {
        try (Writer writer = new FileWriter(jsonFilePath)) {
            gson.toJson(data, writer);
            System.out.println("Successfully wrote objects to JSON: " + jsonFilePath);
        } catch (IOException e) {
            System.out.println("Error writing to JSON file: " + e.getMessage());
        }
    }

    public static <T> void appendObjectToJson(String jsonFilePath, T newObject, Class<T[]> classArrayType) {
        List<T> existingData = readObjectsFromJson(jsonFilePath, classArrayType);
        existingData.add(newObject);
        writeObjectsToJson(jsonFilePath, existingData, classArrayType);
    }

    public static <T> List<T> readObjectsFromJson(String jsonFilePath, Class<T[]> classArrayType) {
        List<T> objects = new ArrayList<>();
        try (Reader reader = new FileReader(jsonFilePath)) {
            T[] array = gson.fromJson(reader, classArrayType);
            if (array != null) {
                for (T obj : array) {
                    objects.add(obj);
                }
            }
            System.out.println("Successfully read objects from JSON.");
        } catch (FileNotFoundException e) {
            System.out.println("JSON file not found. Returning empty list.");
        } catch (IOException e) {
            System.out.println("Error reading JSON file: " + e.getMessage());
        }
        return objects;
    }

    public static void removeProductFromCart(String jsonFilePath, String username, String productName) {
        List<JsonObject> usersCart = readObjectsFromJson(jsonFilePath, JsonObject[].class);
        for (JsonObject user : usersCart) {
            if (user.get("username").getAsString().equals(username)) {
                JsonArray items = user.getAsJsonArray("items");
                for (int i = 0; i < items.size(); i++) {
                    JsonObject item = items.get(i).getAsJsonObject();
                    if (item.get("productName").getAsString().equals(productName)) {
                        items.remove(i);
                        writeObjectsToJson(jsonFilePath, usersCart, JsonObject[].class);
                        return;
                    }
                }
            }
        }
    }

    public static void modifyCartQuantity(String jsonFilePath, String username, Product product) {
        List<JsonObject> usersCart = readObjectsFromJson(jsonFilePath, JsonObject[].class);

        for (JsonObject user : usersCart) {
            if (user.get("username").getAsString().equals(username)) {
                JsonArray items = user.getAsJsonArray("items");

                for (int i = 0; i < items.size(); i++) {
                    JsonObject item = items.get(i).getAsJsonObject();
                    if (item.get("productName").getAsString().equals(product.getProductName())) {
                        int newQuantity = product.getQuantity();
                        if (newQuantity > 0) {
                            item.addProperty("quantity", newQuantity);
                            System.out.println("Updated " + product.getProductName() + " to quantity " + newQuantity + " in " + username + "'s cart.");
                        } else {
                            items.remove(i);
                            System.out.println(product.getProductName() + " removed from " + username + "'s cart as quantity is 0 or less.");
                        }
                        writeObjectsToJson(jsonFilePath, usersCart, JsonObject[].class);
                        return;
                    }
                }
            }
        }
        System.out.println("Product not found in cart.");
    }



}



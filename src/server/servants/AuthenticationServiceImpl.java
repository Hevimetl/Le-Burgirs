package server.servants;

import server.Server;
import utility.exceptions.AlreadyLoggedInException;
import utility.exceptions.InvalidCredentialsException;
import utility.exceptions.InvalidPasswordException;
import utility.exceptions.UserExistsException;
import utility.interfaces.AuthenticationService;
import utility.interfaces.CallbackService;
import utility.objects.User;
import server.parser.JsonParser;

import javax.swing.*;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.server.Unreferenced;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

public class AuthenticationServiceImpl extends UnicastRemoteObject implements AuthenticationService, Unreferenced {
    private final DefaultListModel<String> clientListModel;
    private final Set<String> activeUsers;
    private final List<CallbackService> clients = new CopyOnWriteArrayList<>();
    private final List<User> users;

    public AuthenticationServiceImpl(DefaultListModel<String> clientListModel) throws RemoteException {
        super();
        this.clientListModel = clientListModel;
        users = JsonParser.readObjectsFromJson("src/database/userData.json", User[].class);
        activeUsers = new HashSet<>();
    }


    public boolean isUsernameUnique(String username) throws RemoteException {
        return users.stream().noneMatch(user -> user.getUserName().equals(username));
    }

    public boolean isPasswordValid(String password) throws RemoteException {
        String passwordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,20}$";
        return Pattern.matches(passwordRegex, password);
    }

    @Override
    public synchronized String authenticateUser(User user) throws RemoteException {
        users.clear();
        users.addAll(JsonParser.readObjectsFromJson("src/database/userData.json", User[].class));
        if (activeUsers.contains(user.getUserName())) {
            throw new AlreadyLoggedInException();
        }
        for (User existingUser : users) {
            if (existingUser.getUserName().equals(user.getUserName()) &&
                    existingUser.getPassword().equals(user.getPassword())) {
                activeUsers.add(user.getUserName()); // Mark user as logged in
                SwingUtilities.invokeLater(() -> clientListModel.addElement(user.getUserName()));
                Server.log(user.getUserName(), "Login", "User logged in successfully.");
                return existingUser.isManager() ? "MANAGER" : "CUSTOMER";
            }
        }
        throw new InvalidCredentialsException();
    }


    @Override
    public synchronized String registerUser(User user) throws RemoteException { //Changes: Can be void ata
        if (!isUsernameUnique(user.getUserName())) {
            throw new UserExistsException();
        }
        if (!isPasswordValid(user.getPassword())) {
            throw new InvalidPasswordException();
        }

        // Append the new user to the JSON file
        JsonParser.appendObjectToJson("src/database/userData.json", user, User[].class);

        // Refresh the users list from the JSON file
        users.clear();
        users.addAll(JsonParser.readObjectsFromJson("src/database/userData.json", User[].class));
        return "SUCCESS";
    }

    @Override
    public synchronized void logoutUser(String username) throws RemoteException {
        activeUsers.remove(username);
        SwingUtilities.invokeLater(() -> clientListModel.removeElement(username));
        Server.log(username, "Logout", "User disconnected from server.");

    }

    public void notifyAllClients() throws RemoteException {
        List<CallbackService> toRemove = new ArrayList<>();
        for (CallbackService callback : clients) {
            try {
                callback.sendShutdownMessage();
            } catch (RemoteException e) {
                toRemove.add(callback);
            }
        }

        // Remove unresponsive clients after iteration
        clients.removeAll(toRemove);
    }
    @Override
    public void registerForUpdates(CallbackService callback) throws RemoteException {
        clients.add(callback);
    }

    public List <User> loadUsers(){
        return JsonParser.readObjectsFromJson("src/database/userData.json", User[].class);
    }

    @Override
    public void unreferenced() {
        System.out.println("A client has disconnected.");
    }

}

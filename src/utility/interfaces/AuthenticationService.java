package utility.interfaces;

import utility.objects.User;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface AuthenticationService extends Remote {
    String authenticateUser(User user) throws RemoteException;
    String registerUser(User user) throws RemoteException;
    void logoutUser (String username) throws RemoteException;
    void notifyAllClients() throws RemoteException;
    void registerForUpdates(CallbackService callback) throws RemoteException;
}
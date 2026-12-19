package utility.interfaces;

import utility.objects.Product;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface CallbackService extends Remote {
    void notifyProductUpdate(List<Product> updatedProducts) throws RemoteException;
    void sendShutdownMessage() throws RemoteException;
}

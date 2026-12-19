package client.common.model;

import utility.exceptions.AlreadyLoggedInException;
import utility.exceptions.InvalidCredentialsException;
import utility.exceptions.InvalidPasswordException;
import utility.exceptions.UserExistsException;
import utility.interfaces.AuthenticationService;
import utility.objects.User;

import java.rmi.RemoteException;

public class Authentication {
    private User currentUser;
    private AuthenticationService authStub;

    public Authentication(AuthenticationService authStub) {
        this.authStub = authStub;
    }

    public String login(String username, String password) throws RemoteException, InvalidCredentialsException, AlreadyLoggedInException {
            User user = new User(username, password, false);
            String result = authStub.authenticateUser(user);
            if (result.equals("MANAGER") || result.equals("CUSTOMER")) {
                this.currentUser = user;  // Store on successful login
            }
            return result;
    }

    public String register(String username, String password) throws RemoteException, UserExistsException, InvalidPasswordException {
        return authStub.registerUser(new User(username, password));
    }

    public void setAuthStub(AuthenticationService authStub) {
        this.authStub = authStub;
    }

    public User getUser() {
        return currentUser;
    }
}
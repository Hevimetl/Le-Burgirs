package client.common.controller;

import client.Client;
import client.common.view.AuthenticationView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AuthenticationController {
    private final AuthenticationView view;
    private final Client client;

    public AuthenticationController(AuthenticationView view, Client client) {
        this.client = client;
        this.view = view;
        attachListeners();
    }

    // Attach action listeners to login button
    private void attachListeners() {
        view.addLoginListener(new LoginListener());
        view.addRegisterListener(new RegisterListener());
        view.addGuestListener(event -> {
            view.closeWindow();
            client.showGuestDashboard();
        });
    }

    // Listener for handling login action
    private class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.closeWindow();
            client.showGuestDashboard();
        }
    }



    // Listener for handling register action
    private class RegisterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.displayMessage("Portfolio showcase mode does not require an account.");
            view.switchToLogin();
        }
    }

}

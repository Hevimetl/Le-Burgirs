package client.common.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class AuthenticationView extends JPanel {
    private CardLayout cardLayout;
    private JPanel loginPanel, registerPanel;
    private JLabel HaveAnAccount;
    private JButton LoginNow;
    private JLabel NewPassword;
    private JLabel NewUsername;
    private JLabel RegisterBackground;
    private JButton RegisterConfirm;
    private JPasswordField RegisterPasswordInput;
    private JTextField RegisterUsernameInput;
    private JLabel LoginBackground;
    private JPasswordField LoginPasswordInput;
    private JTextField LoginUsernameInput;
    private JLabel NoAccountYet;
    private JLabel Password;
    private JButton RegisterHere;
    private JButton SignIn;
    private JButton GuestLogin;
    private JLabel Username;

    public AuthenticationView() {
        cardLayout = new CardLayout();
        setLayout(cardLayout);

        loginPanel = createLoginPanel();
        registerPanel = createRegisterPanel();

        add(loginPanel, "Login");
        add(registerPanel, "Register");
        cardLayout.show(this, "Login");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        Password = new JLabel();
        Username = new JLabel();
        SignIn = new JButton();
        GuestLogin = new JButton();
        NoAccountYet = new JLabel();
        RegisterHere = new JButton();
        LoginPasswordInput = new JPasswordField();
        LoginUsernameInput = new JTextField();
        LoginBackground = new JLabel();

        Password.setFont(new Font("Arial", 0, 12));
        Password.setForeground(new Color(255, 255, 255));
        Password.setText("Password:");
        panel.add(Password);
        Password.setBounds(470, 230, 70, 14);

        Username.setFont(new Font("Arial", 0, 12));
        Username.setForeground(new Color(255, 255, 255));
        Username.setText("Username:");
        panel.add(Username);
        Username.setBounds(470, 150, 70, 14);

        SignIn.setBackground(new Color(244, 203, 0));
        SignIn.setFont(new Font("Arial", 1, 14));
        SignIn.setText("SIGN IN");
        SignIn.setBorderPainted(false);
        SignIn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(SignIn);
        SignIn.setBounds(505, 340, 180, 37);

        GuestLogin.setBackground(new Color(35, 35, 45));
        GuestLogin.setFont(new Font("Arial", 1, 12));
        GuestLogin.setForeground(new Color(244, 203, 0));
        GuestLogin.setText("LOGIN AS GUEST");
        GuestLogin.setBorder(BorderFactory.createLineBorder(new Color(244, 203, 0)));
        GuestLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(GuestLogin);
        GuestLogin.setBounds(505, 387, 180, 37);

        NoAccountYet.setFont(new Font("Arial", 0, 12));
        NoAccountYet.setForeground(new Color(255, 255, 255));
        NoAccountYet.setText("Dont have an account yet?");
        panel.add(NoAccountYet);
        NoAccountYet.setBounds(470, 440, 160, 14);

        RegisterHere.setBackground(new Color(0, 0, 0));
        RegisterHere.setFont(new Font("Arial", 0, 12));
        RegisterHere.setForeground(new Color(244, 203, 0));
        RegisterHere.setText("REGISTER HERE!");
        RegisterHere.setBorder(null);
        RegisterHere.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(RegisterHere);
        RegisterHere.setBounds(630, 438, 110, 20);

        panel.add(LoginPasswordInput);
        LoginPasswordInput.setBounds(470, 262, 260, 30);
        panel.add(LoginUsernameInput);
        LoginUsernameInput.setBounds(470, 180, 260, 30);

        LoginBackground.setIcon(new ImageIcon(getClass().getResource("/images/Login_LeBurgirs.png")));
        panel.add(LoginBackground);
        LoginBackground.setBounds(0, 0, 800, 600);

        RegisterHere.addActionListener(e -> switchToRegister());
        return panel;
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        NewUsername = new JLabel();
        NewPassword = new JLabel();
        HaveAnAccount = new JLabel();
        RegisterConfirm = new JButton();
        LoginNow = new JButton();
        RegisterPasswordInput = new JPasswordField();
        RegisterUsernameInput = new JTextField();
        RegisterBackground = new JLabel();

        NewUsername.setFont(new Font("Arial", 0, 12));
        NewUsername.setForeground(new Color(255, 255, 255));
        NewUsername.setText("New Username:");
        panel.add(NewUsername);
        NewUsername.setBounds(470, 150, 90, 14);

        NewPassword.setFont(new Font("Arial", 0, 12));
        NewPassword.setForeground(new Color(255, 255, 255));
        NewPassword.setText("New Password:");
        panel.add(NewPassword);
        NewPassword.setBounds(470, 230, 90, 14);

        HaveAnAccount.setFont(new Font("Arial", 0, 12));
        HaveAnAccount.setForeground(new Color(255, 255, 255));
        HaveAnAccount.setText("Have an account?");
        panel.add(HaveAnAccount);
        HaveAnAccount.setBounds(500, 440, 110, 14);

        RegisterConfirm.setBackground(new Color(244, 203, 0));
        RegisterConfirm.setFont(new Font("Arial", 1, 14));
        RegisterConfirm.setText("CONFIRM");
        RegisterConfirm.setBorderPainted(false);
        RegisterConfirm.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(RegisterConfirm);
        RegisterConfirm.setBounds(505, 340, 180, 37);

        LoginNow.setBackground(new Color(0, 0, 0));
        LoginNow.setFont(new Font("Arial", 0, 12));
        LoginNow.setForeground(new Color(244, 203, 0));
        LoginNow.setText("LOGIN NOW!");
        LoginNow.setBorder(null);
        LoginNow.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(LoginNow);
        LoginNow.setBounds(615, 438, 90, 20);
        panel.add(RegisterPasswordInput);
        RegisterPasswordInput.setBounds(470, 262, 260, 30);
        panel.add(RegisterUsernameInput);
        RegisterUsernameInput.setBounds(470, 180, 260, 30);

        RegisterBackground.setIcon(new ImageIcon(getClass().getResource("/images/Register_LeBurgirs.png")));
        panel.add(RegisterBackground);
        RegisterBackground.setBounds(0, 0, 800, 600);

        LoginNow.addActionListener(e -> switchToLogin());
        return panel;
    }

    public void switchToRegister() {
        cardLayout.show(this, "Register");
    }

    public void switchToLogin() {
        cardLayout.show(this, "Login");
    }

    public String getLoginUsername() {
        return LoginUsernameInput.getText();
    }

    public String getLoginPassword() {
        return new String(LoginPasswordInput.getPassword());
    }

    public String getRegisterUsername() {
        return RegisterUsernameInput.getText();
    }

    public String getRegisterPassword() {
        return new String(RegisterPasswordInput.getPassword());
    }

    public void addLoginListener(ActionListener listener) {
        SignIn.addActionListener(listener);
    }

    public void addGuestListener(ActionListener listener) {
        GuestLogin.addActionListener(listener);
    }

    public void addRegisterListener(ActionListener listener) {
        RegisterConfirm.addActionListener(listener);
    }

    public void displayError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void displayMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Le Burgirs", JOptionPane.INFORMATION_MESSAGE);
    }

    public void closeWindow() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            if (frame != null) {
                frame.dispose();
            }
        });
    }
}

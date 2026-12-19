package client.customer.view;

import client.utility.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AboutUsView extends JPanel {
    private javax.swing.JButton AboutUs;
    private javax.swing.JPanel DarkBlueBackground;
    private javax.swing.JLabel DateLabel;
    private javax.swing.JButton FoodMenu;
    private javax.swing.JLabel LeBurgirsLogo;
    private javax.swing.JPanel NavigationMenu;
    private javax.swing.JButton OrderHistory;
    private javax.swing.JLabel Poster;
    private javax.swing.JSeparator SeparatorYellow;
    private javax.swing.JLabel Slogan;
    private javax.swing.JLabel Username;

    public AboutUsView(MainFrame frame, String userName) {
        DarkBlueBackground = new javax.swing.JPanel();
        NavigationMenu = new javax.swing.JPanel();
        LeBurgirsLogo = new javax.swing.JLabel();
        FoodMenu = new javax.swing.JButton();
        AboutUs = new javax.swing.JButton();
        OrderHistory = new javax.swing.JButton();
        DateLabel = new javax.swing.JLabel();
        Username = new javax.swing.JLabel();
        SeparatorYellow = new javax.swing.JSeparator();
        Poster = new javax.swing.JLabel();
        Slogan = new javax.swing.JLabel();


        setLayout(null);

        DarkBlueBackground.setBackground(new java.awt.Color(49, 48, 63));
        DarkBlueBackground.setMaximumSize(new java.awt.Dimension(1024, 728));
        DarkBlueBackground.setMinimumSize(new java.awt.Dimension(1024, 728));

        NavigationMenu.setBackground(new java.awt.Color(35, 35, 45));
        NavigationMenu.setPreferredSize(new java.awt.Dimension(110, 730));

        LeBurgirsLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/LeBurgirs_Logo(90x100).png")));
        LeBurgirsLogo.setText("jLabel3");

        FoodMenu.setBackground(new java.awt.Color(33, 33, 43));
        FoodMenu.setForeground(new java.awt.Color(255, 255, 255));
        FoodMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BurgerMenu.png")));
        FoodMenu.setBorder(null);
        FoodMenu.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        AboutUs.setBackground(new java.awt.Color(33, 33, 43));
        AboutUs.setForeground(new java.awt.Color(255, 255, 255));
        AboutUs.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/AboutUs.png")));
        AboutUs.setBorder(null);
        AboutUs.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        OrderHistory.setBackground(new java.awt.Color(33, 33, 43));
        OrderHistory.setForeground(new java.awt.Color(255, 255, 255));
        OrderHistory.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/OrderHistory.png")));
        OrderHistory.setBorder(null);
        OrderHistory.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));


        javax.swing.GroupLayout NavigationMenuLayout = new javax.swing.GroupLayout(NavigationMenu);
        NavigationMenu.setLayout(NavigationMenuLayout);
        NavigationMenuLayout.setHorizontalGroup(
                NavigationMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(LeBurgirsLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addContainerGap())
                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addGroup(NavigationMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(OrderHistory, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(AboutUs, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(FoodMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(27, Short.MAX_VALUE))
        );
        NavigationMenuLayout.setVerticalGroup(
                NavigationMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(LeBurgirsLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(49, 49, 49)
                                .addComponent(FoodMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(OrderHistory, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(AboutUs, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(66, 66, 66))
        );

        DateLabel.setFont(new java.awt.Font("Arial", 0, 18));
        DateLabel.setForeground(new java.awt.Color(255, 255, 255));
        DateLabel.setText("Date");
        DateLabel.setPreferredSize(new java.awt.Dimension(200, 30));
        DateLabel.setSize(DateLabel.getPreferredSize());


        Username.setFont(new java.awt.Font("Arial", 0, 24));
        Username.setForeground(new java.awt.Color(255, 255, 255));
        Username.setText("Username");

        SeparatorYellow.setBackground(new java.awt.Color(255, 255, 102));
        SeparatorYellow.setForeground(new java.awt.Color(255, 255, 51));

        Poster.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/SAVOR THY FLAVOR!.png")));

        Slogan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/About us.png")));

        javax.swing.GroupLayout DarkBlueBackgroundLayout = new javax.swing.GroupLayout(DarkBlueBackground);
        DarkBlueBackground.setLayout(DarkBlueBackgroundLayout);
        DarkBlueBackgroundLayout.setHorizontalGroup(
                DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                .addComponent(NavigationMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                                .addGap(18, 18, 18)
                                                .addGroup(DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(Username, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(DateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(SeparatorYellow, javax.swing.GroupLayout.PREFERRED_SIZE, 875, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                                .addGap(40, 40, 40)
                                                .addComponent(Poster)
                                                .addGap(34, 34, 34)
                                                .addComponent(Slogan)))
                                .addContainerGap(21, Short.MAX_VALUE))
        );
        DarkBlueBackgroundLayout.setVerticalGroup(
                DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(NavigationMenu, javax.swing.GroupLayout.DEFAULT_SIZE, 728, Short.MAX_VALUE)
                        .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(Username)
                                .addGap(18, 18, 18)
                                .addComponent(DateLabel)
                                .addGap(18, 18, 18)
                                .addComponent(SeparatorYellow, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(Slogan)
                                        .addComponent(Poster))
                                .addContainerGap(92, Short.MAX_VALUE))
        );

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String date = dateFormat.format(new Date());
        DateLabel.setText(DateLabel.getText() + " " + date);

        add(DarkBlueBackground);
        DarkBlueBackground.setBounds(0, 0, 1024, 728);
        setUsername(userName);

        AboutUs.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("About Us");
            }
        });
        

        OrderHistory.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("Order History");
            }
        });

        FoodMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("Menu Selection");
            }
        });


    }

    public void setUsername (String username){
        Username.setText(username);
    }

}
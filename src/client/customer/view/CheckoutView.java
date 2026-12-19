package client.customer.view;

import client.utility.MainFrame;
import client.utility.UITheme;
import utility.objects.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class CheckoutView extends JPanel {

    private javax.swing.JButton ADD;
    private javax.swing.JButton BILLOUT;
    private javax.swing.JLabel CartIcon;
    private javax.swing.JTable CartTable;
    private javax.swing.JScrollPane CartTableScrollPane;
    private javax.swing.JButton DELETE;
    private javax.swing.JPanel DarkBlueBackground;
    private javax.swing.JLabel Date_Label;
    private javax.swing.JButton Exit;
    private javax.swing.JButton FoodMenu;
    private javax.swing.JLabel ImageInput;
    private javax.swing.JPanel ImagePlaceHolder;
    private javax.swing.JLabel LeBurgirsLogo;
    private javax.swing.JPanel NavigationMenu;
    private javax.swing.JButton OrderHistory;
    private javax.swing.JButton OrderHistory1;
    private javax.swing.JPanel OrderOutputBackground;
    private javax.swing.JButton REMOVE;
    private javax.swing.JSeparator SeparatorYellow;
    private javax.swing.JLabel Total;
    private javax.swing.JLabel TotalPrice;
    private javax.swing.JLabel Username_Label1;
    private javax.swing.JLabel YourCart;
    private javax.swing.JSpinner jSpinner1;
    private String selectedProduct;

    public CheckoutView(MainFrame frame) {
        DarkBlueBackground = new javax.swing.JPanel();
        NavigationMenu = new javax.swing.JPanel();
        LeBurgirsLogo = new javax.swing.JLabel();
        Exit = new javax.swing.JButton();
        FoodMenu = new javax.swing.JButton();
        OrderHistory = new javax.swing.JButton();
        OrderHistory1 = new javax.swing.JButton();
        OrderOutputBackground = new javax.swing.JPanel();
        ImagePlaceHolder = new javax.swing.JPanel();
        ImageInput = new javax.swing.JLabel();
        YourCart = new javax.swing.JLabel();
        Total = new javax.swing.JLabel();
        TotalPrice = new javax.swing.JLabel();
        BILLOUT = new javax.swing.JButton();
        CartIcon = new javax.swing.JLabel();
        CartTableScrollPane = new javax.swing.JScrollPane();
        CartTable = new javax.swing.JTable();
        SeparatorYellow = new javax.swing.JSeparator();
        Username_Label1 = new javax.swing.JLabel();
        Date_Label = new javax.swing.JLabel();
        ADD = new javax.swing.JButton();
        REMOVE = new javax.swing.JButton();
        jSpinner1 = new javax.swing.JSpinner();
        DELETE = new javax.swing.JButton();

        setLayout(null);

        DarkBlueBackground.setBackground(new java.awt.Color(49, 48, 63));

        NavigationMenu.setBackground(new java.awt.Color(33, 33, 43));
        NavigationMenu.setPreferredSize(new java.awt.Dimension(110, 728));

        LeBurgirsLogo.setIcon(new javax.swing.ImageIcon("src/images/LeBurgirs_Logo(90x100).png")); // NOI18N
        LeBurgirsLogo.setText("jLabel1");

        Exit.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Exit.setText("EXIT");

        FoodMenu.setBackground(new java.awt.Color(33, 33, 43));
        FoodMenu.setIcon(new javax.swing.ImageIcon("src/images/BurgerMenu.png")); // NOI18N
        FoodMenu.setBorder(null);

        OrderHistory.setBackground(new java.awt.Color(33, 33, 43));
        OrderHistory.setIcon(new javax.swing.ImageIcon("src/images/OrderHistory.png")); // NOI18N
        OrderHistory.setBorder(null);

        OrderHistory1.setBackground(new java.awt.Color(33, 33, 43));
        OrderHistory1.setIcon(new javax.swing.ImageIcon("src/images/AboutUs.png")); // NOI18N
        OrderHistory1.setBorder(null);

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
                                        .addComponent(Exit, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(OrderHistory1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                                .addComponent(OrderHistory1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 221, Short.MAX_VALUE)
                                .addComponent(Exit, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(66, 66, 66))
        );

        OrderOutputBackground.setBackground(new java.awt.Color(33, 33, 43));

        ImagePlaceHolder.setBackground(new java.awt.Color(66, 64, 84));

        javax.swing.GroupLayout ImagePlaceHolderLayout = new javax.swing.GroupLayout(ImagePlaceHolder);
        ImagePlaceHolder.setLayout(ImagePlaceHolderLayout);
        ImagePlaceHolderLayout.setHorizontalGroup(
                ImagePlaceHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ImagePlaceHolderLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(ImageInput, javax.swing.GroupLayout.DEFAULT_SIZE, 285, Short.MAX_VALUE)
                                .addContainerGap())
        );
        ImagePlaceHolderLayout.setVerticalGroup(
                ImagePlaceHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(ImagePlaceHolderLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(ImageInput, javax.swing.GroupLayout.DEFAULT_SIZE, 266, Short.MAX_VALUE)
                                .addContainerGap())
        );

        YourCart.setFont(new java.awt.Font("Segoe UI", 0, 18));
        YourCart.setForeground(new java.awt.Color(255, 255, 255));
        YourCart.setText("YOUR CART:");

        Total.setFont(new java.awt.Font("Segoe UI", 1, 14));
        Total.setForeground(new java.awt.Color(255, 255, 51));
        Total.setText("TOTAL:");

        TotalPrice.setForeground(new java.awt.Color(255, 255, 255));
        TotalPrice.setText("jLabel3");

        BILLOUT.setBackground(new java.awt.Color(66, 64, 84));
        BILLOUT.setFont(new java.awt.Font("Segoe UI", 1, 14));
        BILLOUT.setForeground(new java.awt.Color(255, 255, 255));
        BILLOUT.setText("BILLOUT");

        CartIcon.setIcon(new javax.swing.ImageIcon("src/images/Checkout.png"));
        CartIcon.setText("jLabel2");

        javax.swing.GroupLayout OrderOutputBackgroundLayout = new javax.swing.GroupLayout(OrderOutputBackground);
        OrderOutputBackground.setLayout(OrderOutputBackgroundLayout);
        OrderOutputBackgroundLayout.setHorizontalGroup(
                OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                .addGap(70, 70, 70)
                                .addComponent(CartIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(YourCart, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, OrderOutputBackgroundLayout.createSequentialGroup()
                                .addGap(0, 28, Short.MAX_VALUE)
                                .addGroup(OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                                .addComponent(Total, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(TotalPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(ImagePlaceHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(25, 25, 25))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, OrderOutputBackgroundLayout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BILLOUT)
                                .addGap(125, 125, 125))
        );
        OrderOutputBackgroundLayout.setVerticalGroup(
                OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addGroup(OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(YourCart)
                                        .addComponent(CartIcon))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ImagePlaceHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(Total)
                                        .addComponent(TotalPrice))
                                .addGap(29, 29, 29)
                                .addComponent(BILLOUT)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        CartTable.setBackground(new java.awt.Color(66, 64, 84));
        CartTable.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null},
                        {null, null, null},
                        {null, null, null},
                        {null, null, null}
                },
                new String [] {
                        "PRODUCT", "QUANTITY", "PRICE"
                }
        ));
        CartTableScrollPane.setViewportView(CartTable);

        SeparatorYellow.setForeground(new java.awt.Color(255, 255, 51));

        Username_Label1.setFont(new java.awt.Font("Segoe UI", 0, 24));
        Username_Label1.setForeground(new java.awt.Color(255, 255, 255));
        Username_Label1.setText("Username");

        Date_Label.setFont(new java.awt.Font("Segoe UI", 0, 18));
        Date_Label.setForeground(new java.awt.Color(255, 255, 255));
        Date_Label.setText("Date:");

        ADD.setBackground(new java.awt.Color(66, 64, 84));
        ADD.setFont(new java.awt.Font("Segoe UI", 1, 12));
        ADD.setForeground(new java.awt.Color(255, 255, 255));
        ADD.setText("ADD");

        REMOVE.setBackground(new java.awt.Color(66, 64, 84));
        REMOVE.setFont(new java.awt.Font("Segoe UI", 1, 12));
        REMOVE.setForeground(new java.awt.Color(255, 255, 255));
        REMOVE.setText("REMOVE");

        DELETE.setBackground(new java.awt.Color(66, 64, 84));
        DELETE.setFont(new java.awt.Font("Segoe UI", 1, 12));
        DELETE.setForeground(new java.awt.Color(255, 255, 255));
        DELETE.setText("DELETE");

        javax.swing.GroupLayout DarkBlueBackgroundLayout = new javax.swing.GroupLayout(DarkBlueBackground);
        DarkBlueBackground.setLayout(DarkBlueBackgroundLayout);
        DarkBlueBackgroundLayout.setHorizontalGroup(
                DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                .addComponent(NavigationMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(Username_Label1, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(SeparatorYellow, javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(CartTableScrollPane, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 528, Short.MAX_VALUE)
                                                .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                                        .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(18, 18, 18)
                                                        .addComponent(ADD)
                                                        .addGap(18, 18, 18)
                                                        .addComponent(DELETE)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(REMOVE)))
                                        .addComponent(Date_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(OrderOutputBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap())
        );
        DarkBlueBackgroundLayout.setVerticalGroup(
                DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(NavigationMenu, javax.swing.GroupLayout.DEFAULT_SIZE, 730, Short.MAX_VALUE)
                        .addComponent(OrderOutputBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(Username_Label1)
                                .addGap(18, 18, 18)
                                .addComponent(Date_Label)
                                .addGap(18, 18, 18)
                                .addComponent(SeparatorYellow, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(CartTableScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(ADD, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(REMOVE, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(DELETE, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(206, Short.MAX_VALUE))
        );

        add(DarkBlueBackground);
        DarkBlueBackground.setBounds(0, 0, 1030, 730);

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String date = dateFormat.format(new Date());
        Date_Label.setText(Date_Label.getText() + " " + date);
        add(DarkBlueBackground);
        DarkBlueBackground.setBounds(0, 0, 1030, 730);


        OrderHistory1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("About Us");
            }
        });


        CartTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = CartTable.rowAtPoint(e.getPoint());

                if (row >= 0) {
                    Object productName = CartTable.getValueAt(row, 0);
                    selectedProduct = productName.toString();
                }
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
        applyModernTheme();
    }

    private void applyModernTheme() {
        DarkBlueBackground.setBackground(UITheme.CREAM);
        NavigationMenu.setBackground(UITheme.CHARCOAL);
        OrderOutputBackground.setBackground(UITheme.CHARCOAL);
        ImagePlaceHolder.setBackground(UITheme.PAPER);
        Username_Label1.setForeground(UITheme.CHARCOAL);
        Date_Label.setForeground(UITheme.CHARCOAL);
        SeparatorYellow.setForeground(UITheme.AMBER);
        Total.setForeground(UITheme.AMBER);
        TotalPrice.setForeground(Color.WHITE);
        YourCart.setForeground(Color.WHITE);

        UITheme.styleTable(CartTable);
        UITheme.stylePrimaryButton(BILLOUT);
        UITheme.stylePrimaryButton(ADD);
        UITheme.styleSecondaryButton(REMOVE);
        UITheme.styleSecondaryButton(DELETE);
    }

    public void setTableModel1(List<Product> products) {
        String[] columnNames = {"Product Name", "Quantity", "Price"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        for (Product product : products) {
            Object[] rowData = {
                    product.getProductName(),
                    (Object) product.getQuantity(),
                    (Object) product.getPrice()
            };
            tableModel.addRow(rowData);
        }
        CartTable.setModel(tableModel);

        CartTable.setForeground(Color.WHITE);
    }

    public void setProductImage(String imagePath) {
        if (imagePath != null) {
            ImageIcon icon = new ImageIcon(imagePath);
            ImageInput.setIcon(new ImageIcon(scaleToFit(icon, 250, 250)));
        } else {
            ImageInput.setIcon(null);
        }
    }

    private Image scaleToFit(ImageIcon icon, int width, int height) {
        double scale = Math.min((double) width / icon.getIconWidth(), (double) height / icon.getIconHeight());
        int scaledWidth = Math.max(1, (int) Math.round(icon.getIconWidth() * scale));
        int scaledHeight = Math.max(1, (int) Math.round(icon.getIconHeight() * scale));
        return icon.getImage().getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
    }



    public void addCheckOutListener(ActionListener listener) {
        BILLOUT.addActionListener(listener);
    }

    public void addDeductListener(ActionListener listener){
        DELETE.addActionListener(listener);
    }

    public void addAddListener(ActionListener listener){
        ADD.addActionListener(listener);
    }

    public void addCartTableMouseListener(MouseAdapter listener) {
        CartTable.addMouseListener(listener);
    }


    public String getSelectedProduct() {
        return selectedProduct;
    }

    public void addRemoveListener(ActionListener listener) {
        REMOVE.addActionListener(listener);
    }

    public void setTotalPrice(String price) {
        TotalPrice.setText(price);
    }

    public void showErrorDialog(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void setUsername (String username){
        Username_Label1.setText(username);
    }

    public void setDate(String date){
        Date_Label.setText(Date_Label.getText() + " " + date);
    }

    public int getSelectedQuantity() {
        return (Integer) jSpinner1.getValue();
    }

}
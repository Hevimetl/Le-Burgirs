package client.customer.view;

import client.utility.MainFrame;
import client.utility.UITheme;
import utility.objects.Product;
import javax.swing.*;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.awt.*;

public class MenuSelectionView extends JPanel {
    private javax.swing.JButton AboutUs;
    private javax.swing.JToggleButton AddToCart;
    private javax.swing.JLabel CartIcon;
    private javax.swing.JTable CartTable;
    private javax.swing.JToggleButton CheckoutButton;
    private javax.swing.JPanel DarkBlueBackground_Panel;
    private javax.swing.JLabel Date_Label;
    private javax.swing.JLabel DescriptionLabel;
    private javax.swing.JPanel DescriptionPlaceHolder;
    private javax.swing.JList<String> FoodList;
    private javax.swing.JScrollPane FoodListScrollPlane;
    private javax.swing.JButton FoodMenu;
    private javax.swing.JLabel ImageInput;
    private javax.swing.JPanel ImagePlaceHolder;
    private javax.swing.JLabel LeBurgirsLogo;
    private javax.swing.JPanel NavigationMenu;
    private javax.swing.JButton OrderHistory;
    private javax.swing.JPanel OrderOutputBackground;
    private javax.swing.JLabel PriceInput;
    private javax.swing.JSpinner QuantitySpinner;
    private javax.swing.JToggleButton Reset;
    private javax.swing.JTextField SearchBar;
    private javax.swing.JButton SearchButton;
    private javax.swing.JLabel SearchIcon;
    private javax.swing.JSeparator SeparatorYellow;
    private javax.swing.JLabel Username_Label1;
    private javax.swing.JLabel YourCart;
    private javax.swing.JScrollPane jScrollPane2;
    private MainFrame frame;

    public MenuSelectionView(MainFrame frame){

        this.frame = frame;
        DarkBlueBackground_Panel = new javax.swing.JPanel();
        NavigationMenu = new javax.swing.JPanel();
        LeBurgirsLogo = new javax.swing.JLabel();
        FoodMenu = new javax.swing.JButton();
        OrderHistory = new javax.swing.JButton();
        AboutUs = new javax.swing.JButton();
        Date_Label = new javax.swing.JLabel();
        Username_Label1 = new javax.swing.JLabel();
        SeparatorYellow = new javax.swing.JSeparator();
        OrderOutputBackground = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        CartTable = new javax.swing.JTable();
        YourCart = new javax.swing.JLabel();
        CartIcon = new javax.swing.JLabel();
        Reset = new javax.swing.JToggleButton();
        CheckoutButton = new javax.swing.JToggleButton();
        SearchBar = new javax.swing.JTextField();
        SearchIcon = new javax.swing.JLabel();
        FoodListScrollPlane = new javax.swing.JScrollPane();
        FoodList = new javax.swing.JList<>();
        ImagePlaceHolder = new javax.swing.JPanel();
        ImageInput = new javax.swing.JLabel();
        PriceInput = new javax.swing.JLabel();
        DescriptionPlaceHolder = new javax.swing.JPanel();
        DescriptionLabel = new javax.swing.JLabel();
        SearchButton = new javax.swing.JButton();
        AddToCart = new javax.swing.JToggleButton();
        QuantitySpinner = new javax.swing.JSpinner();

        setLayout(null);

        DarkBlueBackground_Panel.setBackground(new java.awt.Color(49, 48, 63));
        DarkBlueBackground_Panel.setMaximumSize(new java.awt.Dimension(1024, 728));
        DarkBlueBackground_Panel.setMinimumSize(new java.awt.Dimension(1024, 728));

        NavigationMenu.setBackground(new java.awt.Color(35, 35, 45));
        NavigationMenu.setPreferredSize(new java.awt.Dimension(110, 730));

        LeBurgirsLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/LeBurgirs_Logo(90x100).png")));
        LeBurgirsLogo.setText("jLabel3");

        FoodMenu.setBackground(new java.awt.Color(33, 33, 43));
        FoodMenu.setForeground(new java.awt.Color(255, 255, 255));
        FoodMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/BurgerMenu.png")));
        FoodMenu.setBorder(null);
        FoodMenu.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));


        OrderHistory.setBackground(new java.awt.Color(33, 33, 43));
        OrderHistory.setForeground(new java.awt.Color(255, 255, 255));
        OrderHistory.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/AboutUs.png")));
        OrderHistory.setBorder(null);
        OrderHistory.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        AboutUs.setBackground(new java.awt.Color(33, 33, 43));
        AboutUs.setForeground(new java.awt.Color(255, 255, 255));
        AboutUs.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/OrderHistory.png")));
        AboutUs.setBorder(null);
        AboutUs.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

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
                                        .addComponent(AboutUs, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(OrderHistory, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                                .addComponent(AboutUs, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(OrderHistory, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(66, 66, 66))
        );

        Date_Label.setFont(new java.awt.Font("Arial", 0, 18));
        Date_Label.setForeground(new java.awt.Color(255, 255, 255));
        Date_Label.setText("Date:");
        Date_Label.setPreferredSize(new java.awt.Dimension(200, 30));

        Username_Label1.setFont(new java.awt.Font("Arial", 0, 24));
        Username_Label1.setForeground(new java.awt.Color(255, 255, 255));
        Username_Label1.setText("Username");

        SeparatorYellow.setBackground(new java.awt.Color(255, 255, 102));
        SeparatorYellow.setForeground(new java.awt.Color(255, 255, 51));

        OrderOutputBackground.setBackground(new java.awt.Color(33, 33, 43));

        CartTable.setBackground(new java.awt.Color(66, 64, 84));
        CartTable.setForeground(new java.awt.Color(255, 255, 255));
        CartTable.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null},
                        {null, null, null},
                        {null, null, null},
                        {null, null, null}
                },
                new String [] {
                        "PRODUCT", "QUANTITY", "UNIT PRICE"
                }
        ));
        jScrollPane2.setViewportView(CartTable);

        YourCart.setFont(new java.awt.Font("Segoe UI", 0, 18));
        YourCart.setForeground(new java.awt.Color(255, 255, 255));
        YourCart.setText("YOUR CART:");

        CartIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Checkout.png")));
        CartIcon.setText("jLabel2");

        Reset.setBackground(new java.awt.Color(66, 64, 84));
        Reset.setForeground(new java.awt.Color(255, 255, 255));
        Reset.setText("RESET");

        CheckoutButton.setBackground(new java.awt.Color(66, 64, 84));
        CheckoutButton.setForeground(new java.awt.Color(255, 255, 255));
        CheckoutButton.setText("CHECKOUT");

        javax.swing.GroupLayout OrderOutputBackgroundLayout = new javax.swing.GroupLayout(OrderOutputBackground);
        OrderOutputBackground.setLayout(OrderOutputBackgroundLayout);
        OrderOutputBackgroundLayout.setHorizontalGroup(
                OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                .addGroup(OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                                .addGap(72, 72, 72)
                                                .addComponent(CartIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(YourCart, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                                .addGap(34, 34, 34)
                                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                                .addGap(91, 91, 91)
                                                .addComponent(Reset, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(CheckoutButton)))
                                .addContainerGap(80, Short.MAX_VALUE))
        );
        OrderOutputBackgroundLayout.setVerticalGroup(
                OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                .addGap(78, 78, 78)
                                .addGroup(OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(YourCart)
                                        .addComponent(CartIcon))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 346, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(Reset, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(CheckoutButton, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        SearchBar.setBackground(new java.awt.Color(66, 64, 84));
        SearchBar.setForeground(new java.awt.Color(255, 255, 51));

        SearchIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/WhiteSearchIcon(30x30).png")));
        SearchIcon.setText("jLabel1");

        FoodList.setBackground(new java.awt.Color(66, 64, 84));
        FoodList.setForeground(new java.awt.Color(255, 255, 255));
        FoodList.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        FoodListScrollPlane.setViewportView(FoodList);

        ImagePlaceHolder.setBackground(new java.awt.Color(66, 64, 84));

        PriceInput.setForeground(new java.awt.Color(255, 255, 51));

        javax.swing.GroupLayout ImagePlaceHolderLayout = new javax.swing.GroupLayout(ImagePlaceHolder);
        ImagePlaceHolder.setLayout(ImagePlaceHolderLayout);
        ImagePlaceHolderLayout.setHorizontalGroup(
                ImagePlaceHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(ImagePlaceHolderLayout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(ImageInput, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(PriceInput, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                                .addContainerGap())
        );
        ImagePlaceHolderLayout.setVerticalGroup(
                ImagePlaceHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ImagePlaceHolderLayout.createSequentialGroup()
                                .addContainerGap(32, Short.MAX_VALUE)
                                .addGroup(ImagePlaceHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(ImageInput, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(PriceInput, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(30, 30, 30))
        );

        DescriptionPlaceHolder.setBackground(new java.awt.Color(66, 64, 84));
        DescriptionLabel.setForeground(Color.WHITE);


        javax.swing.GroupLayout DescriptionPlaceHolderLayout = new javax.swing.GroupLayout(DescriptionPlaceHolder);
        DescriptionPlaceHolder.setLayout(DescriptionPlaceHolderLayout);
        DescriptionPlaceHolderLayout.setHorizontalGroup(
                DescriptionPlaceHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(DescriptionPlaceHolderLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(DescriptionLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 289, Short.MAX_VALUE)
                                .addContainerGap())
        );
        DescriptionPlaceHolderLayout.setVerticalGroup(
                DescriptionPlaceHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(DescriptionPlaceHolderLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(DescriptionLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                                .addContainerGap())
        );

        SearchButton.setBackground(new java.awt.Color(66, 64, 84));
        SearchButton.setFont(new java.awt.Font("Segoe UI", 1, 12));
        SearchButton.setForeground(new java.awt.Color(255, 255, 51));
        SearchButton.setText("SEARCH");

        AddToCart.setBackground(new java.awt.Color(66, 64, 84));
        AddToCart.setForeground(new java.awt.Color(255, 255, 255));
        AddToCart.setText("ADD TO CART");

        javax.swing.GroupLayout DarkBlueBackground_PanelLayout = new javax.swing.GroupLayout(DarkBlueBackground_Panel);
        DarkBlueBackground_Panel.setLayout(DarkBlueBackground_PanelLayout);
        DarkBlueBackground_PanelLayout.setHorizontalGroup(
                DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                .addComponent(NavigationMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                .addGap(112, 112, 112)
                                                .addComponent(SearchIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(SearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(SearchButton)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                .addGap(18, 18, 18)
                                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                                        .addComponent(SeparatorYellow, javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                                                .addComponent(Date_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(0, 0, Short.MAX_VALUE))
                                                                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                                                .addGap(6, 6, 6)
                                                                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                                        .addComponent(ImagePlaceHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                        .addComponent(DescriptionPlaceHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                .addGap(18, 18, Short.MAX_VALUE)
                                                                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                                        .addComponent(FoodListScrollPlane, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                                                                .addComponent(AddToCart)
                                                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                                                                .addComponent(QuantitySpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                                                .addGap(7, 7, 7)))
                                                                .addGap(18, 18, 18))
                                                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                                .addComponent(Username_Label1, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                                .addComponent(OrderOutputBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        DarkBlueBackground_PanelLayout.setVerticalGroup(
                DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(NavigationMenu, javax.swing.GroupLayout.DEFAULT_SIZE, 728, Short.MAX_VALUE)
                        .addComponent(OrderOutputBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(Username_Label1)
                                .addGap(18, 18, 18)
                                .addComponent(Date_Label)
                                .addGap(19, 19, 19)
                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(SearchIcon)
                                        .addComponent(SearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(SearchButton))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SeparatorYellow, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                .addComponent(ImagePlaceHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(DescriptionPlaceHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(FoodListScrollPlane))
                                .addGap(12, 12, 12)
                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(QuantitySpinner)
                                        .addComponent(AddToCart, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(185, Short.MAX_VALUE))
        );

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String date = dateFormat.format(new Date());
        Date_Label.setText(Date_Label.getText() + " " + date);
        add(DarkBlueBackground_Panel);
        DarkBlueBackground_Panel.setBounds(0, 0, 1024, 728);

        FoodMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("Food Menu");
            }
        });

        OrderHistory.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("About Us");
            }
        });

        AboutUs.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("Order History");
            }
        });

        CheckoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("Checkout");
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

        AboutUs.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("About Us");
            }
        });
        applyModernTheme();
    }

    private void applyModernTheme() {
        DarkBlueBackground_Panel.setBackground(UITheme.CREAM);
        NavigationMenu.setBackground(UITheme.CHARCOAL);
        OrderOutputBackground.setBackground(UITheme.CHARCOAL);
        ImagePlaceHolder.setBackground(UITheme.PAPER);
        DescriptionPlaceHolder.setBackground(UITheme.PAPER);
        Date_Label.setForeground(UITheme.CHARCOAL);
        Username_Label1.setForeground(UITheme.CHARCOAL);
        PriceInput.setForeground(UITheme.CRIMSON);
        DescriptionLabel.setForeground(UITheme.CHARCOAL);
        YourCart.setForeground(Color.WHITE);
        SeparatorYellow.setForeground(UITheme.AMBER);

        UITheme.styleTextField(SearchBar);
        UITheme.styleTable(CartTable);
        FoodList.setBackground(UITheme.PAPER);
        FoodList.setForeground(UITheme.CHARCOAL);
        FoodList.setSelectionBackground(new Color(255, 226, 184));
        FoodList.setSelectionForeground(UITheme.CHARCOAL);

        UITheme.stylePrimaryButton(SearchButton);
        UITheme.stylePrimaryButton(AddToCart);
        UITheme.stylePrimaryButton(CheckoutButton);
        UITheme.styleSecondaryButton(Reset);
    }
    public void updateProductList(List<Product> products) {
        DefaultListModel<String> listModel = new DefaultListModel<>();

        for (Product product : products) {
            String displayText = product.getProductName() + " (Available: " + product.getQuantity() + ")";
            listModel.addElement(displayText);
        }

        FoodList.setModel(listModel);
    }

    public void updateCartTable(List<Product> products) {
        DefaultTableModel tableModel = new DefaultTableModel(new String[]{"Product", "Quantity", "Price"}, 0);

        for (Product product : products) {
            Object[] rowData = {product.getProductName(), product.getQuantity(), product.getPrice()};
            tableModel.addRow(rowData);
        }

        CartTable.setModel(tableModel);
        System.out.println("Cart table updated with " + products.size() + " items");
    }

    public void setSelectedProduct(String productName) {
        DefaultListModel<String> model = (DefaultListModel<String>) FoodList.getModel();
        for (int i = 0; i < model.getSize(); i++) {
            if (model.getElementAt(i).startsWith(productName)) {
                FoodList.setSelectedIndex(i);
                break;
            }
        }
    }

    public String getSelectedProduct() {
        String selectedValue = FoodList.getSelectedValue();
        if (selectedValue != null) {
            return selectedValue.split("\\(")[0].trim();
        }
        return null;
    }

    public int getSelectedQuantity() {
        return (Integer) QuantitySpinner.getValue();
    }

    public void setProductImage(String imagePath) {
        if (imagePath != null) {
            ImageIcon icon = new ImageIcon(imagePath);
            ImageInput.setIcon(new ImageIcon(scaleToFit(icon, 220, 220)));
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


    public void setProductPrice(double price) {
        PriceInput.setText("Price: ₱" + price);
    }


    public void setProductDescription(String description) {
        DescriptionLabel.setText(description);
    }

    public void addAddToCartListener(ActionListener listener) {
        AddToCart.addActionListener(listener);
    }

    public void addResetListener(ActionListener listener) {
        Reset.addActionListener(listener);
    }

    public void addSearchListener(ActionListener listener) {
        SearchButton.addActionListener(listener);
    }

    public void addCheckoutListener(ActionListener listener) {
        CheckoutButton.addActionListener(listener);
    }

    public String getSearch(){
        return SearchBar.getText();
    }

    public void addProductSelectionListener(ListSelectionListener listener) {
        FoodList.addListSelectionListener(listener);
    }

    public void showErrorDialog(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }
    public boolean showConfirmationDialog(String message, String title) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), title, true);
        dialog.setLayout(new BorderLayout());

        JLabel messageLabel = new JLabel(message);
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        dialog.add(messageLabel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton yesButton = new JButton("Yes");
        JButton noButton = new JButton("No");

        boolean[] userChoice = new boolean[1];

        yesButton.addActionListener(e -> {
            userChoice[0] = true;
            dialog.dispose();
        });

        noButton.addActionListener(e -> {
            userChoice[0] = false;
            dialog.dispose();
        });

        buttonPanel.add(yesButton);
        buttonPanel.add(noButton);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        return userChoice[0];
    }


    public void setUsername (String username){
        Username_Label1.setText(username);
    }

}

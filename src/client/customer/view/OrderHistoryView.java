package client.customer.view;

import client.utility.MainFrame;
import utility.objects.Order;
import utility.objects.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderHistoryView extends JPanel {
    private JButton AboutUs;
    private JPanel DarkBlueBackground_Panel;
    private JLabel Date;
    private JToggleButton Display;
    private JButton FoodMenu;
    private JTextField FromDate;
    private JLabel FromLabel;
    private JLabel LeBurgirsLogo;
    private JPanel NavigationMenu;
    private JButton OrderHistory;
    private JLabel OrderHistoryLabel;
    private JScrollPane OrderHistoryScrollPane;
    private JTable OrderHistoryTable;
    private JTextField SearchBar;
    private JButton SearchButton;
    private JLabel SearchIcon;
    private JSeparator SeparatorYellow;
    private JTextField ToDate;
    private JLabel ToLabel;
    private JLabel Username;



    public OrderHistoryView(MainFrame frame) {

        DarkBlueBackground_Panel = new JPanel();
        SearchIcon = new JLabel();
        NavigationMenu = new JPanel();
        LeBurgirsLogo = new JLabel();
        FoodMenu = new JButton();
        AboutUs = new JButton();
        OrderHistory = new JButton();
        Date = new JLabel();
        Username = new JLabel();
        SeparatorYellow = new JSeparator();
        OrderHistoryLabel = new JLabel();
        OrderHistoryScrollPane = new JScrollPane();
        OrderHistoryTable = new JTable();
        FromDate = new JTextField();
        ToLabel = new JLabel();
        FromLabel = new JLabel();
        ToDate = new JTextField();
        Display = new JToggleButton();
        SearchBar = new JTextField();
        SearchButton = new JButton();

        DarkBlueBackground_Panel.setBackground(new java.awt.Color(49, 48, 63));
        DarkBlueBackground_Panel.setMaximumSize(new java.awt.Dimension(1024, 728));
        DarkBlueBackground_Panel.setMinimumSize(new java.awt.Dimension(1024, 728));

        SearchIcon.setIcon(new ImageIcon(getClass().getResource("/images/WhiteSearchIcon(30x30).png")));
        SearchIcon.setText("jLabel1");

        NavigationMenu.setBackground(new java.awt.Color(35, 35, 45));
        NavigationMenu.setPreferredSize(new java.awt.Dimension(110, 730));

        LeBurgirsLogo.setIcon(new ImageIcon(getClass().getResource("/images/LeBurgirs_Logo(90x100).png")));
        LeBurgirsLogo.setText("jLabel3");

        FoodMenu.setBackground(new java.awt.Color(33, 33, 43));
        FoodMenu.setForeground(new java.awt.Color(255, 255, 255));
        FoodMenu.setIcon(new ImageIcon(getClass().getResource("/images/BurgerMenu.png")));
        FoodMenu.setBorder(null);
        FoodMenu.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));


        AboutUs.setBackground(new java.awt.Color(33, 33, 43));
        AboutUs.setForeground(new java.awt.Color(255, 255, 255));
        AboutUs.setIcon(new ImageIcon(getClass().getResource("/images/AboutUs.png")));
        AboutUs.setBorder(null);
        AboutUs.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        OrderHistory.setBackground(new java.awt.Color(33, 33, 43));
        OrderHistory.setForeground(new java.awt.Color(255, 255, 255));
        OrderHistory.setIcon(new ImageIcon(getClass().getResource("/images/OrderHistory.png")));
        OrderHistory.setBorder(null);
        OrderHistory.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));


        GroupLayout NavigationMenuLayout = new GroupLayout(NavigationMenu);
        NavigationMenu.setLayout(NavigationMenuLayout);
        NavigationMenuLayout.setHorizontalGroup(
                NavigationMenuLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(LeBurgirsLogo, GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addContainerGap())
                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addGroup(NavigationMenuLayout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                        .addComponent(OrderHistory, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)

                                        .addComponent(AboutUs, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(FoodMenu, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(27, Short.MAX_VALUE))
        );
        NavigationMenuLayout.setVerticalGroup(
                NavigationMenuLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(LeBurgirsLogo, GroupLayout.PREFERRED_SIZE, 110, GroupLayout.PREFERRED_SIZE)
                                .addGap(49, 49, 49)
                                .addComponent(FoodMenu, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(OrderHistory, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(AboutUs, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 221, Short.MAX_VALUE)
                                .addGap(66, 66, 66))
        );

        Date.setFont(new java.awt.Font("Arial", 0, 18));
        Date.setForeground(new java.awt.Color(255, 255, 255));
        Date.setText("Date:");
        Date.setPreferredSize(new java.awt.Dimension(200, 30));

        Username.setFont(new java.awt.Font("Arial", 0, 24));
        Username.setForeground(new java.awt.Color(255, 255, 255));
        Username.setText("Username");

        SeparatorYellow.setBackground(new java.awt.Color(255, 255, 102));
        SeparatorYellow.setForeground(new java.awt.Color(255, 255, 51));

        OrderHistoryLabel.setFont(new java.awt.Font("Segoe UI", 0, 24));
        OrderHistoryLabel.setForeground(new java.awt.Color(255, 255, 51));
        OrderHistoryLabel.setText("ORDER HISTORY");

        OrderHistoryTable.setBackground(new java.awt.Color(66, 64, 84));
        OrderHistoryTable.setForeground(new java.awt.Color(255, 255, 255));
        OrderHistoryTable.setModel(new DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null},
                        {null, null, null, null, null},
                        {null, null, null, null, null},
                        {null, null, null, null, null}
                },
                new String [] {
                        "ORDER ID", "ITEMS", "TOTAL PRICE", "CUSTOMER  NUMBER", "DATE"
                }
        ) {
            Class[] types = new Class [] {
                    Integer.class, Object.class, Double.class, Integer.class, Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        OrderHistoryScrollPane.setViewportView(OrderHistoryTable);

        FromDate.setBackground(new java.awt.Color(66, 64, 84));
        FromDate.setForeground(new java.awt.Color(255, 255, 51));

        ToLabel.setFont(new java.awt.Font("Segoe UI", 1, 12));
        ToLabel.setForeground(new java.awt.Color(255, 255, 51));
        ToLabel.setText("TO:");

        FromLabel.setFont(new java.awt.Font("Segoe UI", 1, 12));
        FromLabel.setForeground(new java.awt.Color(255, 255, 51));
        FromLabel.setText("FROM:");

        ToDate.setBackground(new java.awt.Color(66, 64, 84));
        ToDate.setForeground(new java.awt.Color(255, 255, 51));

        Display.setBackground(new java.awt.Color(66, 64, 84));
        Display.setFont(new java.awt.Font("Segoe UI", 1, 12));
        Display.setForeground(new java.awt.Color(255, 255, 51));
        Display.setText("DISPLAY");

        SearchBar.setBackground(new java.awt.Color(66, 64, 84));
        SearchBar.setForeground(new java.awt.Color(255, 255, 51));

        SearchButton.setBackground(new java.awt.Color(66, 64, 84));
        SearchButton.setFont(new java.awt.Font("Segoe UI", 1, 12));
        SearchButton.setForeground(new java.awt.Color(255, 255, 51));
        SearchButton.setText("SEARCH");

        GroupLayout DarkBlueBackground_PanelLayout = new GroupLayout(DarkBlueBackground_Panel);
        DarkBlueBackground_Panel.setLayout(DarkBlueBackground_PanelLayout);
        DarkBlueBackground_PanelLayout.setHorizontalGroup(
                DarkBlueBackground_PanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                .addComponent(NavigationMenu, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(OrderHistoryScrollPane, GroupLayout.PREFERRED_SIZE, 830, GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                                .addComponent(FromLabel)
                                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(FromDate, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                                                                .addGap(18, 18, 18)
                                                                .addComponent(ToLabel)
                                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(ToDate, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                                                                .addGap(18, 18, 18)
                                                                .addComponent(Display)
                                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                .addComponent(SearchIcon, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(SearchBar, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(SearchButton, GroupLayout.PREFERRED_SIZE, 79, GroupLayout.PREFERRED_SIZE)
                                                                .addGap(4, 4, 4)))
                                                .addContainerGap(40, Short.MAX_VALUE))
                                        .addGroup(GroupLayout.Alignment.TRAILING, DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(OrderHistoryLabel)
                                                .addGap(361, 361, 361))
                                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                                .addGap(18, 18, 18)
                                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                        .addComponent(Username, GroupLayout.PREFERRED_SIZE, 119, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(Date, GroupLayout.PREFERRED_SIZE, 49, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(SeparatorYellow, GroupLayout.PREFERRED_SIZE, 869, GroupLayout.PREFERRED_SIZE))
                                                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        DarkBlueBackground_PanelLayout.setVerticalGroup(
                DarkBlueBackground_PanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(NavigationMenu, GroupLayout.DEFAULT_SIZE, 728, Short.MAX_VALUE)
                        .addGroup(DarkBlueBackground_PanelLayout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(Username)
                                .addGap(18, 18, 18)
                                .addComponent(Date)
                                .addGap(18, 18, 18)
                                .addComponent(SeparatorYellow, GroupLayout.PREFERRED_SIZE, 10, GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(OrderHistoryLabel)
                                .addGap(21, 21, 21)
                                .addGroup(DarkBlueBackground_PanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(FromDate, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(ToLabel)
                                        .addComponent(FromLabel)
                                        .addComponent(ToDate, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Display)
                                        .addComponent(SearchBar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(SearchIcon)
                                        .addComponent(SearchButton))
                                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(OrderHistoryScrollPane, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        GroupLayout layout = new GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGap(0, 1024, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(DarkBlueBackground_Panel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGap(0, 728, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(DarkBlueBackground_Panel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE)))
        );

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String date = dateFormat.format(new Date());
        Date.setText(Date.getText() + " " + date);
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

    }
    public void setTableModel1(List<Order> orders) {
        String[] columnNames = {"Order ID", "Items", "Total Price", "Customer Number", "Date"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        for (Order order : orders) {
            Object[] rowData = {
                    order.getOrderId(),
                    (order.getItems()),
                    order.getTotalPrice(),
                    order.getCustomerNumber(),
                    order.formattedDate()
            };
            tableModel.addRow(rowData);
        }
        OrderHistoryTable.setModel(tableModel);
    }

    public void updateTable(List<Order> filteredOrders) {
        String[] columnNames = {"Order ID", "Items", "Total Price", "Customer Number", "Date"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        for (Order order : filteredOrders) {
            List<String> productNames = new ArrayList<>();
            for (Product product : order.getItems()) {
                productNames.add(product.getProductName());
            }
            String productNamesString = String.join(", ", productNames);

            Object[] rowData = {
                    order.getOrderId(),
                    productNamesString,
                    order.getTotalPrice(),
                    order.getCustomerNumber(),
                    order.getDate()
            };

            tableModel.addRow(rowData);
        }

        OrderHistoryTable.setModel(tableModel);
    }

    public void filterDisplayListener(ActionListener listener) {
        Display.addActionListener(listener);
    }

    public void searchButtonListener(ActionListener listener) {
        SearchButton.addActionListener(listener);
    }

    public JTable getOrderTable() {
        return OrderHistoryTable;
    }

    public JTextField getFromTextField() {
        return FromDate;
    }

    public JTextField getToTextField() {
        return ToDate;
    }

    public JTextField getSearchBar() {
        return SearchBar;
    }

    public void setUsername (String username){
        Username.setText(username);
    }

    public void showErrorDialog(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }
}
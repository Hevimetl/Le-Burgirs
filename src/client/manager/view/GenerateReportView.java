package client.manager.view;

import client.utility.MainFrame;
import utility.objects.Order;
import utility.objects.Product;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class GenerateReportView extends JPanel {

    private javax.swing.JPanel DarkBlueBackground;
    private javax.swing.JPanel DashboardBackground;
    private javax.swing.JLabel DashboardLabel;
    private javax.swing.JScrollPane DashboardScrollPane;
    private javax.swing.JTable DashboardTable;
    private javax.swing.JLabel Date;
    private javax.swing.JPanel FilterBackground;
    private javax.swing.JButton Statistics;
    private javax.swing.JLabel From;
    private javax.swing.JTextField FromInput;
    private javax.swing.JLabel From_YrMonthDay;
    private javax.swing.JLabel LeBurgirsLogo;
    private javax.swing.JPanel NavigationMenu;
    private javax.swing.JButton Update;
    private javax.swing.JButton Proceed;
    private javax.swing.JButton Reset;
    private javax.swing.JTextField SearchBar;
    private javax.swing.JButton SearchButton;
    private javax.swing.JLabel SearchIcon;
    private javax.swing.JSeparator SeparatorYellow;
    private javax.swing.JLabel To;
    private javax.swing.JTextField ToInput;
    private javax.swing.JLabel To_YrMonthDay;
    private javax.swing.JLabel TotalRevenue;
    private javax.swing.JTextField TotalRevenueOutput;
    private javax.swing.JLabel Username;
    private javax.swing.JSeparator jSeparator1;
    // End of variables declaration

    public GenerateReportView (MainFrame frame) {

        DarkBlueBackground = new javax.swing.JPanel();
        NavigationMenu = new javax.swing.JPanel();
        LeBurgirsLogo = new javax.swing.JLabel();
        Statistics = new javax.swing.JButton();
        Update = new javax.swing.JButton();
        Date = new javax.swing.JLabel();
        Username = new javax.swing.JLabel();
        DashboardBackground = new javax.swing.JPanel();
        SeparatorYellow = new javax.swing.JSeparator();
        DashboardLabel = new javax.swing.JLabel();
        SearchIcon = new javax.swing.JLabel();
        SearchBar = new javax.swing.JTextField();
        SearchButton = new javax.swing.JButton();
        DashboardScrollPane = new javax.swing.JScrollPane();
        DashboardTable = new javax.swing.JTable();
        FilterBackground = new javax.swing.JPanel();
        From = new javax.swing.JLabel();
        To = new javax.swing.JLabel();
        FromInput = new javax.swing.JTextField();
        ToInput = new javax.swing.JTextField();
        Proceed = new javax.swing.JButton();
        Reset = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        From_YrMonthDay = new javax.swing.JLabel();
        To_YrMonthDay = new javax.swing.JLabel();
        TotalRevenue = new javax.swing.JLabel();
        TotalRevenueOutput = new javax.swing.JTextField();

        setLayout(null);

        DarkBlueBackground.setBackground(new java.awt.Color(49, 48, 63));
        DarkBlueBackground.setMaximumSize(new java.awt.Dimension(1024, 728));
        DarkBlueBackground.setMinimumSize(new java.awt.Dimension(1024, 728));

        NavigationMenu.setBackground(new java.awt.Color(35, 35, 45));
        NavigationMenu.setPreferredSize(new java.awt.Dimension(110, 730));

        LeBurgirsLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/LeBurgirs_Logo(90x100).png"))); // NOI18N
        LeBurgirsLogo.setText("jLabel3");

        Statistics.setBackground(new java.awt.Color(33, 33, 43));
        Statistics.setForeground(new java.awt.Color(255, 255, 255));
        Statistics.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Statistics.png"))); // NOI18N
        Statistics.setBorder(null);
        Statistics.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        Update.setBackground(new java.awt.Color(33, 33, 43));
        Update.setForeground(new java.awt.Color(255, 255, 255));
        Update.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Update.png"))); // NOI18N
        Update.setBorder(null);
        Update.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));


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
                                        .addComponent(Update, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Statistics, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(27, Short.MAX_VALUE))
        );
        NavigationMenuLayout.setVerticalGroup(
                NavigationMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(LeBurgirsLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(49, 49, 49)
                                .addComponent(Statistics, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(Update, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 299, Short.MAX_VALUE)
                                .addGap(66, 66, 66))
        );

        Date.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Date.setForeground(new java.awt.Color(255, 255, 255));
        Date.setText("Date:");

        Username.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        Username.setForeground(new java.awt.Color(255, 255, 255));
        Username.setText("Username");

        DashboardBackground.setBackground(new java.awt.Color(33, 33, 43));

        SeparatorYellow.setBackground(new java.awt.Color(255, 255, 102));
        SeparatorYellow.setForeground(new java.awt.Color(255, 255, 51));

        DashboardLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        DashboardLabel.setForeground(new java.awt.Color(255, 255, 51));
        DashboardLabel.setText("DASHBOARD");

        SearchIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/WhiteSearchIcon(30x30).png"))); // NOI18N
        SearchIcon.setText("jLabel1");

        SearchBar.setBackground(new java.awt.Color(66, 64, 84));
        SearchBar.setForeground(new java.awt.Color(255, 255, 51));

        SearchButton.setBackground(new java.awt.Color(66, 64, 84));
        SearchButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        SearchButton.setForeground(new java.awt.Color(255, 255, 51));
        SearchButton.setText("SEARCH");

        DashboardTable.setBackground(new java.awt.Color(64, 64, 84));
        DashboardTable.setForeground(new java.awt.Color(255, 255, 255));
        DashboardTable.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null},
                        {null, null, null},
                        {null, null, null},
                        {null, null, null}
                },
                new String [] {
                        "DATE", "PRODUCT", "PRICE"
                }
        ) {
            Class[] types = new Class [] {
                    java.lang.Object.class, java.lang.Object.class, java.lang.Double.class
            };

        });
        DashboardScrollPane.setViewportView(DashboardTable);
        // Align "Total Price" column to the left

        DefaultTableCellRenderer leftAlignRenderer = new DefaultTableCellRenderer();
        leftAlignRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        DashboardTable.getColumnModel().getColumn(2).setCellRenderer(leftAlignRenderer);

        FilterBackground.setBackground(new java.awt.Color(64, 64, 84));

        From.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        From.setForeground(new java.awt.Color(255, 255, 51));
        From.setText("FROM:");

        To.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        To.setForeground(new java.awt.Color(255, 255, 51));
        To.setText("TO:");

        FromInput.setBackground(new java.awt.Color(66, 64, 84));
        FromInput.setForeground(new java.awt.Color(255, 255, 51));

        ToInput.setBackground(new java.awt.Color(66, 64, 84));
        ToInput.setForeground(new java.awt.Color(255, 255, 51));

        Proceed.setBackground(new java.awt.Color(66, 64, 84));
        Proceed.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Proceed.setForeground(new java.awt.Color(255, 255, 51));
        Proceed.setText("PROCEED");

        Reset.setBackground(new java.awt.Color(66, 64, 84));
        Reset.setFont(new java.awt.Font("Segoe UI", 1, 14));
        Reset.setForeground(new java.awt.Color(255, 255, 51));
        Reset.setText("RESET");

        jSeparator1.setForeground(new java.awt.Color(255, 255, 51));

        From_YrMonthDay.setForeground(new java.awt.Color(255, 255, 51));
        From_YrMonthDay.setText("yyyy-mm-dd");

        To_YrMonthDay.setForeground(new java.awt.Color(255, 255, 51));
        To_YrMonthDay.setText("yyyy-mm-dd");

        TotalRevenue.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        TotalRevenue.setForeground(new java.awt.Color(255, 255, 51));
        TotalRevenue.setText("TOTAL REVENUE: ");

        TotalRevenueOutput.setBackground(new java.awt.Color(64, 64, 84));
        TotalRevenueOutput.setForeground(new java.awt.Color(255, 255, 51));

        javax.swing.GroupLayout FilterBackgroundLayout = new javax.swing.GroupLayout(FilterBackground);
        FilterBackground.setLayout(FilterBackgroundLayout);
        FilterBackgroundLayout.setHorizontalGroup(
                FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(FilterBackgroundLayout.createSequentialGroup()
                                .addGroup(FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(FilterBackgroundLayout.createSequentialGroup()
                                                .addGap(23, 23, 23)
                                                .addGroup(FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(FilterBackgroundLayout.createSequentialGroup()
                                                                .addComponent(Proceed)
                                                                .addGap(18, 18, 18)
                                                                .addComponent(Reset))
                                                        .addGroup(FilterBackgroundLayout.createSequentialGroup()
                                                                .addGroup(FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(From, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(To, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addGroup(FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addGroup(FilterBackgroundLayout.createSequentialGroup()
                                                                                .addComponent(FromInput, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(18, 18, 18)
                                                                                .addComponent(From_YrMonthDay))
                                                                        .addGroup(FilterBackgroundLayout.createSequentialGroup()
                                                                                .addComponent(ToInput, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(18, 18, 18)
                                                                                .addComponent(To_YrMonthDay))))
                                                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(FilterBackgroundLayout.createSequentialGroup()
                                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(TotalRevenue, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(TotalRevenueOutput, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(26, 26, 26))
        );
        FilterBackgroundLayout.setVerticalGroup(
                FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(FilterBackgroundLayout.createSequentialGroup()
                                .addGap(29, 29, 29)
                                .addGroup(FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(From)
                                        .addComponent(FromInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(From_YrMonthDay))
                                .addGap(18, 18, 18)
                                .addGroup(FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(To)
                                        .addComponent(ToInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(To_YrMonthDay))
                                .addGap(33, 33, 33)
                                .addGroup(FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(Proceed)
                                        .addComponent(Reset))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(37, 37, 37)
                                .addGroup(FilterBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(TotalRevenue)
                                        .addComponent(TotalRevenueOutput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );


        javax.swing.GroupLayout DashboardBackgroundLayout = new javax.swing.GroupLayout(DashboardBackground);
        DashboardBackground.setLayout(DashboardBackgroundLayout);
        DashboardBackgroundLayout.setHorizontalGroup(
                DashboardBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(DashboardBackgroundLayout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addComponent(DashboardLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(170, 170, 170)
                                .addComponent(SearchIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SearchButton)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addComponent(SeparatorYellow)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DashboardBackgroundLayout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addComponent(FilterBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(DashboardScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 556, Short.MAX_VALUE)
                                .addGap(22, 22, 22))
        );
        DashboardBackgroundLayout.setVerticalGroup(
                DashboardBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(DashboardBackgroundLayout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addGroup(DashboardBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(DashboardLabel)
                                        .addComponent(SearchIcon)
                                        .addComponent(SearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(SearchButton))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(SeparatorYellow, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(DashboardBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(DashboardScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 431, Short.MAX_VALUE)
                                        .addComponent(FilterBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addContainerGap(39, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout DarkBlueBackgroundLayout = new javax.swing.GroupLayout(DarkBlueBackground);
        DarkBlueBackground.setLayout(DarkBlueBackgroundLayout);
        DarkBlueBackgroundLayout.setHorizontalGroup(
                DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                .addComponent(NavigationMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(Username, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Date, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(DashboardBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(21, Short.MAX_VALUE))
        );
        DarkBlueBackgroundLayout.setVerticalGroup(
                DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(NavigationMenu, javax.swing.GroupLayout.DEFAULT_SIZE, 728, Short.MAX_VALUE)
                        .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(Username)
                                .addGap(18, 18, 18)
                                .addComponent(Date)
                                .addGap(18, 18, 18)
                                .addComponent(DashboardBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
        );

        add(DarkBlueBackground);
        DarkBlueBackground.setBounds(0, 0, 1024, 728);

        Statistics.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("Edit Menu");
            }
        });

        Update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("Generate Report");
            }
        });

    }

    public void updateTable(List<Order> filteredOrders, boolean includeUsername) {
        DefaultTableModel tableModel;

        if (includeUsername) {
            // Table with Username column when searching by username
            tableModel = new DefaultTableModel(new Object[]{"Order ID", "Username", "Items", "Total Price", "Customer Number", "Date"}, 0);
        } else {
            // Table without Username column when searching by date
            tableModel = new DefaultTableModel(new Object[]{"Order ID", "Items", "Total Price", "Customer Number", "Date"}, 0);
        }

        DashboardTable.setModel(tableModel); // Apply the new table model
        double totalRevenue = 0;

        for (Order order : filteredOrders) {
            Object[] rowData;
            if (includeUsername) {
                rowData = new Object[]{order.getOrderId(), order.getUsername(), order.getItems(), order.getTotalPrice(), order.getCustomerNumber(), order.getDate()};
            } else {
                rowData = new Object[]{order.getOrderId(), order.getItems(), order.getTotalPrice(), order.getCustomerNumber(), order.getDate()};
            }

            tableModel.addRow(rowData);
            totalRevenue += order.getTotalPrice();
        }

        TotalRevenueOutput.setText(String.format("%.2f", totalRevenue));
    }


    public void filterDisplayListener(ActionListener listener) {
        Proceed.addActionListener(listener);
    }

    public void ResetButtonListener(ActionListener listener) {
        Reset.addActionListener(listener);
    }

    public void searchButtonListener(ActionListener listener) {
        SearchButton.addActionListener(listener);
    }

    public JTextField getTotalRevenueOutput() {
        return TotalRevenueOutput;
    }

    public JTable getOrderTable() {
        return DashboardTable;
    }

    public JTextField getFromTextField() {
        return FromInput;
    }

    public JTextField getToTextField() {
        return ToInput;
    }

    public JTextField getSearchBar() {
        return SearchBar;
    }

}





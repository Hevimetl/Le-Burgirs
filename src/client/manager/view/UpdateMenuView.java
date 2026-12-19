package client.manager.view;

import client.utility.MainFrame;
import utility.objects.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class UpdateMenuView extends JPanel {
    private javax.swing.JButton SaveChanges_edit;
    private javax.swing.JButton Add;
    private javax.swing.JPanel AddProductBackground_add;
    private javax.swing.JLabel AddProductLabel;
    private javax.swing.JPanel AddProductPanel_add;
    private javax.swing.JScrollPane CartTableScrollPane;
    private javax.swing.JPanel DarkBlueBackground;
    private javax.swing.JButton DashBoard;
    private javax.swing.JLabel Date_Label;
    private javax.swing.JTextField DescriptionInput_add;
    private javax.swing.JTextField DescriptionInput_edit;
    private javax.swing.JLabel DescriptionLabel_add;
    private javax.swing.JLabel DescriptionLabel_edit;
    private javax.swing.JPanel EditMenuPanel;
    private javax.swing.JTable EditMenuTable;
    private javax.swing.JButton EditProduct;
    private javax.swing.JPanel EditProductBackground_add;
    private javax.swing.JLabel EditProductLabel;
    private javax.swing.JPanel EditProduct_edit;
    private javax.swing.JLabel ImageInput_add;
    private javax.swing.JLabel ImageInput_edit;
    private javax.swing.JPanel ImagePlaceHolder_add;
    private javax.swing.JPanel ImagePlaceHolder_edit;
    private javax.swing.JTextField ImgPathInput_add;
    private javax.swing.JTextField ImgPathInput_edit;
    private javax.swing.JLabel ImgPathLabel_add;
    private javax.swing.JLabel ImgPathLabel_edit;
    private javax.swing.JLabel LeBurgirsLogo;
    private javax.swing.JPanel NavigationMenu;
    private javax.swing.JPanel OrderOutputBackground;
    private javax.swing.JTextField PriceInput_add;
    private javax.swing.JTextField PriceInput_edit;
    private javax.swing.JLabel PriceLabel_add;
    private javax.swing.JLabel PriceLabel_edit;
    private javax.swing.JTextField ProductInput_add;
    private javax.swing.JTextField ProductInput_edit;
    private javax.swing.JLabel ProductLabel_add;
    private javax.swing.JLabel ProductLabel_edit;
    private javax.swing.JTextField QuantityInput_add;
    private javax.swing.JLabel QuantityLabel_add;
    private javax.swing.JLabel QuantityLabel_edit;
    private javax.swing.JButton Remove;
    private javax.swing.JSeparator SeparatorYellow;
    private javax.swing.JSeparator SeparatorYellow2;
    private javax.swing.JTabbedPane TabbedPane;
    private javax.swing.JButton UpdateMenu;
    private javax.swing.JLabel Username_Label1;
    private javax.swing.JTextField quantityInput_edit;
    public MainFrame frame;

    public UpdateMenuView(MainFrame frame, String userName) {
        SaveChanges_edit = new javax.swing.JButton();
        DarkBlueBackground = new javax.swing.JPanel();
        NavigationMenu = new javax.swing.JPanel();
        LeBurgirsLogo = new javax.swing.JLabel();
        DashBoard = new javax.swing.JButton();
        UpdateMenu = new javax.swing.JButton();
        OrderOutputBackground = new javax.swing.JPanel();
        TabbedPane = new javax.swing.JTabbedPane();
        EditMenuPanel = new javax.swing.JPanel();
        CartTableScrollPane = new javax.swing.JScrollPane();
        EditMenuTable = new javax.swing.JTable();
        EditProduct = new javax.swing.JButton();
        Remove = new javax.swing.JButton();
        AddProductPanel_add = new javax.swing.JPanel();
        AddProductBackground_add = new javax.swing.JPanel();
        PriceInput_add = new javax.swing.JTextField();
        QuantityInput_add = new javax.swing.JTextField();
        ProductInput_add = new javax.swing.JTextField();
        DescriptionInput_add = new javax.swing.JTextField();
        ProductLabel_add = new javax.swing.JLabel();
        QuantityLabel_add = new javax.swing.JLabel();
        ImgPathLabel_add = new javax.swing.JLabel();
        DescriptionLabel_add = new javax.swing.JLabel();
        SeparatorYellow = new javax.swing.JSeparator();
        AddProductLabel = new javax.swing.JLabel();
        ImagePlaceHolder_add = new javax.swing.JPanel();
        ImageInput_add = new javax.swing.JLabel();
        PriceLabel_add = new javax.swing.JLabel();
        ImgPathInput_add = new javax.swing.JTextField();
        Add = new javax.swing.JButton();
        EditProduct_edit = new javax.swing.JPanel();
        EditProductBackground_add = new javax.swing.JPanel();
        PriceInput_edit = new javax.swing.JTextField();
        quantityInput_edit = new javax.swing.JTextField();
        ProductInput_edit = new javax.swing.JTextField();
        DescriptionInput_edit = new javax.swing.JTextField();
        ProductLabel_edit = new javax.swing.JLabel();
        QuantityLabel_edit = new javax.swing.JLabel();
        ImgPathLabel_edit = new javax.swing.JLabel();
        DescriptionLabel_edit = new javax.swing.JLabel();
        SeparatorYellow2 = new javax.swing.JSeparator();
        EditProductLabel = new javax.swing.JLabel();
        ImagePlaceHolder_edit = new javax.swing.JPanel();
        ImageInput_edit = new javax.swing.JLabel();
        PriceLabel_edit = new javax.swing.JLabel();
        ImgPathInput_edit = new javax.swing.JTextField();
        Username_Label1 = new javax.swing.JLabel();
        Date_Label = new javax.swing.JLabel();

        setBackground(new java.awt.Color(204, 204, 204));
        setLayout(null);

        DarkBlueBackground.setBackground(new java.awt.Color(49, 48, 63));
        DarkBlueBackground.setPreferredSize(new java.awt.Dimension(1024, 728));

        NavigationMenu.setBackground(new java.awt.Color(33, 33, 43));
        NavigationMenu.setPreferredSize(new java.awt.Dimension(110, 728));

        LeBurgirsLogo.setIcon(new javax.swing.ImageIcon("src/images/LeBurgirs_Logo(90x100).png")); // NOI18N
        LeBurgirsLogo.setText("jLabel1");

        DashBoard.setBackground(new java.awt.Color(33, 33, 43));
        DashBoard.setIcon(new javax.swing.ImageIcon("src/images/Statistics.png")); // NOI18N
        DashBoard.setBorder(null);

        UpdateMenu.setBackground(new java.awt.Color(33, 33, 43));
        UpdateMenu.setIcon(new javax.swing.ImageIcon("src/images/Update.png")); // NOI18N
        UpdateMenu.setBorder(null);


        javax.swing.GroupLayout NavigationMenuLayout = new javax.swing.GroupLayout(NavigationMenu);
        NavigationMenu.setLayout(NavigationMenuLayout);
        NavigationMenuLayout.setHorizontalGroup(
                NavigationMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                .addGroup(NavigationMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                                .addGap(9, 9, 9)
                                                .addComponent(LeBurgirsLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                                .addGap(24, 24, 24)
                                                .addGroup(NavigationMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(UpdateMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(DashBoard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                .addContainerGap(10, Short.MAX_VALUE))
        );
        NavigationMenuLayout.setVerticalGroup(
                NavigationMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(NavigationMenuLayout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(LeBurgirsLogo)
                                .addGap(60, 60, 60)
                                .addComponent(DashBoard)
                                .addGap(18, 18, 18)
                                .addComponent(UpdateMenu)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(90, 90, 90))
        );

        OrderOutputBackground.setBackground(new java.awt.Color(33, 33, 43));

        EditMenuPanel.setBackground(new java.awt.Color(66, 64, 84));

        EditMenuTable.setBackground(new java.awt.Color(66, 64, 84));
        EditMenuTable.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null},
                        {null, null, null, null, null},
                        {null, null, null, null, null}
                },
                new String [] {
                        "PRODUCT", "PRICE", "QUANTITY", "IMG PATH", "DESCRIPTION"
                }
        ));
        CartTableScrollPane.setViewportView(EditMenuTable);

        EditProduct.setBackground(new java.awt.Color(66, 64, 84));
        EditProduct.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        EditProduct.setForeground(new java.awt.Color(255, 255, 255));
        EditProduct.setText("EDIT PRODUCT");

        Remove.setBackground(new java.awt.Color(66, 64, 84));
        Remove.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Remove.setForeground(new java.awt.Color(255, 255, 255));
        Remove.setText("REMOVE");

        SaveChanges_edit.setBackground(new java.awt.Color(66, 64, 84));
        SaveChanges_edit.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        SaveChanges_edit.setForeground(new java.awt.Color(255, 255, 255));
        SaveChanges_edit.setText("SAVE CHANGES");

        javax.swing.GroupLayout EditMenuPanelLayout = new javax.swing.GroupLayout(EditMenuPanel);
        EditMenuPanel.setLayout(EditMenuPanelLayout);
        EditMenuPanelLayout.setHorizontalGroup(
                EditMenuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(EditMenuPanelLayout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addGroup(EditMenuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(EditMenuPanelLayout.createSequentialGroup()
                                                .addComponent(Remove)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(EditProduct))
                                        .addComponent(CartTableScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 794, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(33, Short.MAX_VALUE))
        );
        EditMenuPanelLayout.setVerticalGroup(
                EditMenuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(EditMenuPanelLayout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addComponent(CartTableScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 386, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(EditMenuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(EditProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Remove, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(36, Short.MAX_VALUE))
        );

        TabbedPane.addTab("EDIT MENU", EditMenuPanel);

        AddProductPanel_add.setBackground(new java.awt.Color(66, 64, 84));

        AddProductBackground_add.setBackground(new java.awt.Color(49, 48, 63));

        ProductLabel_add.setForeground(new java.awt.Color(255, 255, 255));
        ProductLabel_add.setText("PRODUCT:");

        QuantityLabel_add.setForeground(new java.awt.Color(255, 255, 255));
        QuantityLabel_add.setText("QUANTITY");

        ImgPathLabel_add.setForeground(new java.awt.Color(255, 255, 255));
        ImgPathLabel_add.setText("IMG PATH:");

        DescriptionLabel_add.setForeground(new java.awt.Color(255, 255, 255));
        DescriptionLabel_add.setText("DESCRIPTION:");

        SeparatorYellow.setForeground(new java.awt.Color(255, 255, 51));

        AddProductLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        AddProductLabel.setForeground(new java.awt.Color(255, 255, 51));
        AddProductLabel.setText("ADD PRODUCT");

        ImagePlaceHolder_add.setBackground(new java.awt.Color(66, 64, 84));

        javax.swing.GroupLayout ImagePlaceHolder_addLayout = new javax.swing.GroupLayout(ImagePlaceHolder_add);
        ImagePlaceHolder_add.setLayout(ImagePlaceHolder_addLayout);
        ImagePlaceHolder_addLayout.setHorizontalGroup(
                ImagePlaceHolder_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(ImagePlaceHolder_addLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(ImageInput_add, javax.swing.GroupLayout.DEFAULT_SIZE, 239, Short.MAX_VALUE)
                                .addContainerGap())
        );
        ImagePlaceHolder_addLayout.setVerticalGroup(
                ImagePlaceHolder_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(ImagePlaceHolder_addLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(ImageInput_add, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap())
        );

        PriceLabel_add.setForeground(new java.awt.Color(255, 255, 255));
        PriceLabel_add.setText("PRICE:");

        javax.swing.GroupLayout AddProductBackground_addLayout = new javax.swing.GroupLayout(AddProductBackground_add);
        AddProductBackground_add.setLayout(AddProductBackground_addLayout);
        AddProductBackground_addLayout.setHorizontalGroup(
                AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(AddProductBackground_addLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(SeparatorYellow)
                                .addContainerGap())
                        .addGroup(AddProductBackground_addLayout.createSequentialGroup()
                                .addGap(91, 91, 91)
                                .addGroup(AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(DescriptionLabel_add, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(DescriptionInput_add, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(AddProductBackground_addLayout.createSequentialGroup()
                                                .addGroup(AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(ProductLabel_add, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(QuantityLabel_add, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(ImgPathLabel_add, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(PriceLabel_add, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(30, 30, 30)
                                                .addGroup(AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(ProductInput_add, javax.swing.GroupLayout.DEFAULT_SIZE, 215, Short.MAX_VALUE)
                                                        .addComponent(ImgPathInput_add)
                                                        .addComponent(PriceInput_add)
                                                        .addComponent(QuantityInput_add))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                                .addComponent(ImagePlaceHolder_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(73, 73, 73))
                        .addGroup(AddProductBackground_addLayout.createSequentialGroup()
                                .addGap(333, 333, 333)
                                .addComponent(AddProductLabel)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        AddProductBackground_addLayout.setVerticalGroup(
                AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(AddProductBackground_addLayout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addComponent(AddProductLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SeparatorYellow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(37, 37, 37)
                                .addGroup(AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(AddProductBackground_addLayout.createSequentialGroup()
                                                .addGroup(AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(AddProductBackground_addLayout.createSequentialGroup()
                                                                .addGap(3, 3, 3)
                                                                .addComponent(ProductLabel_add))
                                                        .addComponent(ProductInput_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addGroup(AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(ImgPathLabel_add)
                                                        .addComponent(ImgPathInput_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(15, 15, 15)
                                                .addGroup(AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(PriceLabel_add)
                                                        .addComponent(PriceInput_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addGroup(AddProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(QuantityLabel_add)
                                                        .addComponent(QuantityInput_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addComponent(DescriptionLabel_add)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(DescriptionInput_add, javax.swing.GroupLayout.DEFAULT_SIZE, 51, Short.MAX_VALUE))
                                        .addComponent(ImagePlaceHolder_add, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(29, 29, 29))
        );

        Add.setBackground(new java.awt.Color(66, 64, 84));
        Add.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Add.setForeground(new java.awt.Color(255, 255, 255));
        Add.setText("ADD");

        javax.swing.GroupLayout AddProductPanel_addLayout = new javax.swing.GroupLayout(AddProductPanel_add);
        AddProductPanel_add.setLayout(AddProductPanel_addLayout);
        AddProductPanel_addLayout.setHorizontalGroup(
                AddProductPanel_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(AddProductPanel_addLayout.createSequentialGroup()
                                .addGap(43, 43, 43)
                                .addGroup(AddProductPanel_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(Add)
                                        .addComponent(AddProductBackground_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(29, Short.MAX_VALUE))
        );
        AddProductPanel_addLayout.setVerticalGroup(
                AddProductPanel_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(AddProductPanel_addLayout.createSequentialGroup()
                                .addGap(50, 50, 50)
                                .addComponent(AddProductBackground_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(Add, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(35, Short.MAX_VALUE))
        );

        TabbedPane.addTab("ADD PRODUCT", AddProductPanel_add);

        EditProduct_edit.setBackground(new java.awt.Color(66, 64, 84));

        EditProductBackground_add.setBackground(new java.awt.Color(49, 48, 63));

        ProductLabel_edit.setForeground(new java.awt.Color(255, 255, 255));
        ProductLabel_edit.setText("PRODUCT:");

        QuantityLabel_edit.setForeground(new java.awt.Color(255, 255, 255));
        QuantityLabel_edit.setText("QUANTITY");

        ImgPathLabel_edit.setForeground(new java.awt.Color(255, 255, 255));
        ImgPathLabel_edit.setText("IMG PATH:");

        DescriptionLabel_edit.setForeground(new java.awt.Color(255, 255, 255));
        DescriptionLabel_edit.setText("DESCRIPTION:");

        SeparatorYellow2.setForeground(new java.awt.Color(255, 255, 51));

        EditProductLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        EditProductLabel.setForeground(new java.awt.Color(255, 255, 51));
        EditProductLabel.setText("EDIT PRODUCT");

        ImagePlaceHolder_edit.setBackground(new java.awt.Color(66, 64, 84));

        javax.swing.GroupLayout ImagePlaceHolder_editLayout = new javax.swing.GroupLayout(ImagePlaceHolder_edit);
        ImagePlaceHolder_edit.setLayout(ImagePlaceHolder_editLayout);
        ImagePlaceHolder_editLayout.setHorizontalGroup(
                ImagePlaceHolder_editLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(ImagePlaceHolder_editLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(ImageInput_edit, javax.swing.GroupLayout.DEFAULT_SIZE, 239, Short.MAX_VALUE)
                                .addContainerGap())
        );
        ImagePlaceHolder_editLayout.setVerticalGroup(
                ImagePlaceHolder_editLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(ImagePlaceHolder_editLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(ImageInput_edit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap())
        );

        PriceLabel_edit.setForeground(new java.awt.Color(255, 255, 255));
        PriceLabel_edit.setText("PRICE:");

        javax.swing.GroupLayout EditProductBackground_addLayout = new javax.swing.GroupLayout(EditProductBackground_add);
        EditProductBackground_add.setLayout(EditProductBackground_addLayout);
        EditProductBackground_addLayout.setHorizontalGroup(
                EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(EditProductBackground_addLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(SeparatorYellow2)
                                .addContainerGap())
                        .addGroup(EditProductBackground_addLayout.createSequentialGroup()
                                .addGap(91, 91, 91)
                                .addGroup(EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(DescriptionLabel_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(DescriptionInput_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(EditProductBackground_addLayout.createSequentialGroup()
                                                .addGroup(EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(ProductLabel_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(QuantityLabel_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(ImgPathLabel_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(PriceLabel_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(30, 30, 30)
                                                .addGroup(EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(ProductInput_edit, javax.swing.GroupLayout.DEFAULT_SIZE, 215, Short.MAX_VALUE)
                                                        .addComponent(ImgPathInput_edit)
                                                        .addComponent(PriceInput_edit)
                                                        .addComponent(quantityInput_edit))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                                .addComponent(ImagePlaceHolder_edit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(73, 73, 73))
                        .addGroup(EditProductBackground_addLayout.createSequentialGroup()
                                .addGap(333, 333, 333)
                                .addComponent(EditProductLabel)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        EditProductBackground_addLayout.setVerticalGroup(
                EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(EditProductBackground_addLayout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addComponent(EditProductLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SeparatorYellow2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(37, 37, 37)
                                .addGroup(EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(EditProductBackground_addLayout.createSequentialGroup()
                                                .addGroup(EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(EditProductBackground_addLayout.createSequentialGroup()
                                                                .addGap(3, 3, 3)
                                                                .addComponent(ProductLabel_edit))
                                                        .addComponent(ProductInput_edit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addGroup(EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(ImgPathLabel_edit)
                                                        .addComponent(ImgPathInput_edit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(15, 15, 15)
                                                .addGroup(EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(PriceLabel_edit)
                                                        .addComponent(PriceInput_edit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addGroup(EditProductBackground_addLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(QuantityLabel_edit)
                                                        .addComponent(quantityInput_edit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(18, 18, 18)
                                                .addComponent(DescriptionLabel_edit)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(DescriptionInput_edit, javax.swing.GroupLayout.DEFAULT_SIZE, 51, Short.MAX_VALUE))
                                        .addComponent(ImagePlaceHolder_edit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(29, 29, 29))
        );

        javax.swing.GroupLayout EditProduct_editLayout = new javax.swing.GroupLayout(EditProduct_edit);
        EditProduct_edit.setLayout(EditProduct_editLayout);
        EditProduct_editLayout.setHorizontalGroup(
                EditProduct_editLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(EditProduct_editLayout.createSequentialGroup()
                                .addGap(43, 43, 43)
                                .addGroup(EditProduct_editLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(SaveChanges_edit)
                                        .addComponent(EditProductBackground_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(29, Short.MAX_VALUE))
        );
        EditProduct_editLayout.setVerticalGroup(
                EditProduct_editLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(EditProduct_editLayout.createSequentialGroup()
                                .addGap(50, 50, 50)
                                .addComponent(EditProductBackground_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(SaveChanges_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(41, Short.MAX_VALUE))
        );


        TabbedPane.addTab("EDIT PRODUCT", EditProduct_edit);

        javax.swing.GroupLayout OrderOutputBackgroundLayout = new javax.swing.GroupLayout(OrderOutputBackground);
        OrderOutputBackground.setLayout(OrderOutputBackgroundLayout);
        OrderOutputBackgroundLayout.setHorizontalGroup(
                OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(TabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 869, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(16, Short.MAX_VALUE))
        );
        OrderOutputBackgroundLayout.setVerticalGroup(
                OrderOutputBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(OrderOutputBackgroundLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(TabbedPane)
                                .addContainerGap())
        );

        Username_Label1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Username_Label1.setForeground(new java.awt.Color(255, 255, 255));
        Username_Label1.setText("Username");

        Date_Label.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Date_Label.setForeground(new java.awt.Color(255, 255, 255));
        Date_Label.setText("Date:");

        javax.swing.GroupLayout DarkBlueBackgroundLayout = new javax.swing.GroupLayout(DarkBlueBackground);
        DarkBlueBackground.setLayout(DarkBlueBackgroundLayout);
        DarkBlueBackgroundLayout.setHorizontalGroup(
                DarkBlueBackgroundLayout.createSequentialGroup()
                .addComponent(NavigationMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Username_Label1, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Date_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(OrderOutputBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        
        DarkBlueBackgroundLayout.setVerticalGroup(
                DarkBlueBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(NavigationMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(DarkBlueBackgroundLayout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(Username_Label1)
                                .addGap(18, 18, 18)
                                .addComponent(Date_Label)
                                .addGap(18, 18, 18)
                                .addComponent(OrderOutputBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 73, Short.MAX_VALUE))
        );



        add(DarkBlueBackground);
        DarkBlueBackground.setBounds(0, 0, 1024, 728);




        UpdateMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("Edit Menu");
            }
        });

        DashBoard.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showCard("Generate Report");
            }
        });

        EditProduct.addActionListener(e -> {
            // Retrieve the selected row from the table
            int selectedRow = EditMenuTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a product to edit.");
                return;
            }

            // Retrieve the table model and extract data from each column.
            // Adjust column indices to match your table's layout.
            TableModel model = EditMenuTable.getModel();

            setProductInput_edit(model.getValueAt(selectedRow, 0).toString());
            setImgPathInput_edit(model.getValueAt(selectedRow, 3).toString());
            setPriceInput_edit(Double.parseDouble(model.getValueAt(selectedRow, 1).toString()));
            setQuantityInput_edit(Integer.parseInt(model.getValueAt(selectedRow, 2).toString()));
            setDescriptionInput_edit(model.getValueAt(selectedRow, 4).toString());

            // Switch to the "EDIT PRODUCT" tab
            TabbedPane.setSelectedIndex(2);
        });
    }

    public void updateCartTable(List<Product> products) {
        DefaultTableModel tableModel = new DefaultTableModel(new String[]{"Product", "Price", "Quantity", "ImgPath", "Description" }, 0);

        for (Product product : products) {
            Object[] rowData = {product.getProductName(), product.getPrice(), product.getQuantity(), product.getImage(), product.getDescription()};
            tableModel.addRow(rowData);
        }

        EditMenuTable.setModel(tableModel);
        EditMenuTable.setForeground(Color.WHITE);    }

    public void addProductListener (ActionListener listener){
        Add.addActionListener(listener);
    }

    public void removeProductListener (ActionListener listener){
        Remove.addActionListener(listener);
    }

    public void saveChangesListener (ActionListener listener){
        SaveChanges_edit.addActionListener(listener);
    }


    public String getAddProductDescription(){
        return DescriptionInput_add.getText();
    }

    public String getAddProductName(){
        return ProductInput_add.getText();
    }

    public String getAddProductIMG(){
        return ImgPathInput_add.getText();
    }

    public int getAddProductQuantity(){
        return Integer.parseInt(QuantityInput_add.getText());
    }

    public double getAddProductPrice(){
        return Double.parseDouble(PriceInput_add.getText());
    }


    public String getDescriptionInput_edit() {
        return DescriptionInput_edit.getText();
    }

    public void setDescriptionInput_edit(String description) {
        DescriptionInput_edit.setText(description);
    }

    public String getImgPathInput_edit() {
        return ImgPathInput_edit.getText();
    }

    public void setImgPathInput_edit(String imgPath) {
        ImgPathInput_edit.setText(imgPath);
    }

    public double getPriceInput_edit() {
            return Double.parseDouble(PriceInput_edit.getText());
    }

    public void setPriceInput_edit(double price) {
        PriceInput_edit.setText(String.valueOf(price));
    }

    public String getProductInput_edit() {
        return ProductInput_edit.getText();
    }

    public void setProductInput_edit(String productName) {
        ProductInput_edit.setText(productName);
    }

    public int getQuantityInput_edit() {
            return Integer.parseInt(quantityInput_edit.getText());
    }

    public void setQuantityInput_edit(int quantity) {
        quantityInput_edit.setText(String.valueOf(quantity));
    }


    public Double addProductPrice(){
        return Double.valueOf(PriceInput_add.getText());
    }


    public int addProductQuantity(){
        return Integer.parseInt(QuantityInput_add.getText());
    }

    public String getSelectedProductName() {
        int selectedRow = EditMenuTable.getSelectedRow();

        if (selectedRow == -1) {
            return null; // No row is selected
        }

        return EditMenuTable.getValueAt(selectedRow, 0).toString(); // Assuming product name is in column index 0
    }

    public void showErrorDialog(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }


}
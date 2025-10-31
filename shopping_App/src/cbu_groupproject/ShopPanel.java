/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cbu_groupproject;

/**
 *
 * @author batu
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ShopPanel extends JPanel {

    private JFrame frame;

    public ShopPanel(JFrame frame, Runnable onBackToMain) {
        this.frame = frame;
        setLayout(new BorderLayout());

        JPanel productsPnl = new JPanel(new GridLayout(0, 4, 20, 20));

        Product[] allProducts = Product.products;
        int x = 30, y = 30;
        for (Product prod : allProducts) {
            JPanel prodCard = new JPanel();
            prodCard.setLayout(new BoxLayout(prodCard, BoxLayout.Y_AXIS));
            prodCard.setBorder(BorderFactory.createLineBorder(Color.GRAY));

            ImageIcon icon = new ImageIcon(getClass().getResource(prod.getProductImagePath()));
            Image scaledImg = icon.getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH);
            JLabel imageLbl = new JLabel(new ImageIcon(scaledImg));

            JLabel nameLbl = new JLabel(prod.getProductName());
            JLabel infoLbl = new JLabel("Price: $" + prod.getProductPrice());

            JButton addToCartBtn = new JButton("Add to Cart");
            JButton addToFavoritesBtn = new JButton("Add to Favorites");
            JButton showDescrBtn = new JButton("Description");

            addToCartBtn.addActionListener(e -> {
                if (prod.checkStock(1)) {
                    Cart.addProduct(prod);
                    MainPage.popup(frame, prod.getProductName() + ", added to your cart!", 1000);
                } else {
                    MainPage.popup(frame, "Sorry, " + prod.getProductName() + " is out of stock!", 1000);
                }
            });

            addToFavoritesBtn.addActionListener(e -> {
                User currentUser = MainPage.getCurrentUser();
                if (currentUser != null) {
                    if (DatabaseConnection.isProductInFavorites(currentUser.getUsername(), prod.getProductName())) {
                        MainPage.popup(frame, prod.getProductName() + " is already in your favorites!", 1000);
                    } else {
                        currentUser.addFavoriteProduct(prod);
                        MainPage.popup(frame, prod.getProductName() + " added to favorites!", 1000);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Please login to add products to favorites!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            });

            showDescrBtn.addActionListener(e -> {
                MainPage.popup(frame,
                        "Colour: " + prod.getProductColor()
                        + "\nStock: " + prod.getProductStockNumber()
                        + "\nWeight: " + prod.getProductWeight()+ " gram"
                        + "\nDescription: " + prod.getProductDescriptionInfo(),
                        4000);
            });

            prodCard.add(imageLbl);
            prodCard.add(nameLbl);
            prodCard.add(infoLbl);
            prodCard.add(addToCartBtn);
            prodCard.add(addToFavoritesBtn);
            prodCard.add(showDescrBtn);

            productsPnl.add(prodCard);
        }

        JLabel titleLbl = new JLabel("Welcome to the CBU Shop!");
        titleLbl.setFont(new Font("Arial", Font.BOLD, 20));
        titleLbl.setBounds(300, 8, 300, 30);
        add(titleLbl);

        JButton backBtn = new JButton("Log Out");
        JButton cartBtn = new JButton("Cart");

        JPanel topPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPnl.add(cartBtn);

        JPanel bottomPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPnl.add(backBtn);

        add(bottomPnl, BorderLayout.SOUTH);
        add(topPnl, BorderLayout.NORTH);

        CartPanel cartPnl = new CartPanel(frame);

        cartBtn.addActionListener(e -> {
            frame.setContentPane(new CartPanel(frame));
            frame.revalidate();
            frame.repaint();
        });

        backBtn.addActionListener(e -> {
            MainPage.setCurrentUser(null);
            frame.dispose();
            MainPage.main(new String[0]);
        });

        JScrollPane scrollPane = new JScrollPane(productsPnl);
        add(scrollPane, BorderLayout.CENTER);

    }
}

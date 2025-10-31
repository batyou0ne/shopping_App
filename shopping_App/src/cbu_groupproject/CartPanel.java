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

public class CartPanel extends JPanel {

    public CartPanel(JFrame frame) {
        setLayout(new BorderLayout());

        JLabel titleLbl = new JLabel("Your Cart", SwingConstants.CENTER);
        titleLbl.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLbl, BorderLayout.NORTH);

        JButton backBtn = new JButton("Back to Shop");
        backBtn.addActionListener(e -> {
            frame.setContentPane(new ShopPanel(frame, null));
            frame.revalidate();
            frame.repaint();
        });

        JPanel bottomPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPnl.add(backBtn);
        add(bottomPnl, BorderLayout.SOUTH);

        JPanel productListPnl = new JPanel();
        productListPnl.setBackground(Color.LIGHT_GRAY);
        productListPnl.setLayout(new BoxLayout(productListPnl, BoxLayout.Y_AXIS));
        productListPnl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (Product p : Cart.prodsInCart) {
            JLabel productLbl = new JLabel(p.getProductName() + " - $" + p.getProductPrice());
            productLbl.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            productListPnl.add(productLbl);
        }

        double total = Cart.prodsInCart.stream().mapToDouble(Product::getProductPrice).sum();
        JLabel totalLbl = new JLabel("Total: $" + String.format("%.2f", total));
        totalLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        totalLbl.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        productListPnl.add(totalLbl);

        JScrollPane scrollPane = new JScrollPane(productListPnl);
        scrollPane.setPreferredSize(new Dimension(300, 350));
        scrollPane.setMaximumSize(new Dimension(300, 350));

        JPanel centerGrayScrn = new JPanel();
        centerGrayScrn.setLayout(new BoxLayout(centerGrayScrn, BoxLayout.Y_AXIS));
        centerGrayScrn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centerGrayScrn.setMaximumSize(new Dimension(300, Integer.MAX_VALUE));

        centerGrayScrn.add(scrollPane);

        centerGrayScrn.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton purchaseBtn = new JButton("Purchase");
        purchaseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        purchaseBtn.setMaximumSize(new Dimension(300, 40));
        purchaseBtn.addActionListener(e -> {
            User currentUser = MainPage.getCurrentUser();

            if (currentUser == null) {
                JOptionPane.showMessageDialog(frame,
                        "Please login to make a purchase!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean orderController = true;
            for (Product product : Cart.prodsInCart) {
                Order order = new Order(currentUser, product, currentUser.getCreditCard(), 1);
                if (!order.processOrder()) {
                    orderController = false;
                    JOptionPane.showMessageDialog(frame,
                            "Order failed for: " + product.getProductName()
                            + "\nReason: Not enough stock or invalid credit card",
                            "Order Failed",
                            JOptionPane.ERROR_MESSAGE);
                    break;
                }
            }

            if (orderController) {
                JOptionPane.showMessageDialog(frame,
                        "Order completed successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                Cart.prodsInCart.clear();
                frame.setContentPane(new ShopPanel(frame, null));
                frame.revalidate();
                frame.repaint();
            }
        });
        centerGrayScrn.add(purchaseBtn);
        add(centerGrayScrn, BorderLayout.CENTER);
    }
}

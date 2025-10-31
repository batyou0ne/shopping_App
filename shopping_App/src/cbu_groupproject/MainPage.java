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

public class MainPage extends JFrame {

    private static User currUser;

    public static void setCurrentUser(User currentUser) {
        MainPage.currUser = currentUser;
    }

    public static User getCurrentUser() {
        return currUser;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Main Page");
        frame.setSize(900, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel welcomeTxt = new JLabel("WELCOME TO THE CBU SHOP");
        welcomeTxt.setSize(40, 200);
        welcomeTxt.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel mainPnl = new JPanel();
        mainPnl.setLayout(new BoxLayout(mainPnl, BoxLayout.Y_AXIS));

        JButton loginBtn = new JButton("Login");
        loginBtn.setPreferredSize(new Dimension(150, 40));
        loginBtn.setMaximumSize(new Dimension(150, 40));
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton registerBtn = new JButton("Register");
        registerBtn.setPreferredSize(new Dimension(150, 40));
        registerBtn.setMaximumSize(new Dimension(150, 40));
        registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPnl.add(Box.createRigidArea(new Dimension(0, 200)));
        mainPnl.add(welcomeTxt);
        mainPnl.add(Box.createRigidArea(new Dimension(0, 50)));
        mainPnl.add(loginBtn);
        mainPnl.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPnl.add(registerBtn);

        ShopPanel shopPnl = new ShopPanel(frame, () -> {
            frame.setContentPane(mainPnl);
            frame.revalidate();
            frame.repaint();
        });

        shopPnl.setPreferredSize(new Dimension(800, 600));

        LoginPanel loginPnl = new LoginPanel(frame, mainPnl);

        JButton backBtn1 = new JButton("Back");
        backBtn1.setBounds(130, 350, 100, 30);
        loginPnl.add(backBtn1);

        RegisterPanel registerPnl = new RegisterPanel(frame);
        JButton backBtn2 = new JButton("Back");
        backBtn2.setBounds(130, 350, 100, 30);
        registerPnl.add(backBtn2);

        frame.setContentPane(mainPnl);
        frame.setVisible(true);

        loginBtn.addActionListener(e -> {
            frame.setContentPane(loginPnl);
            frame.revalidate();
            frame.repaint();
        });

        registerBtn.addActionListener(e -> {
            frame.setContentPane(registerPnl);
            frame.revalidate();
            frame.repaint();
        });

        backBtn1.addActionListener(e -> {
            frame.setContentPane(mainPnl);
            frame.revalidate();
            frame.repaint();
        });

        backBtn2.addActionListener(e -> {
            frame.setContentPane(mainPnl);
            frame.revalidate();
            frame.repaint();
        });

    }

    public static void popup(JFrame parent, String message, int durationMillis) {
    JDialog dialog = new JDialog(parent, false);
    dialog.setUndecorated(true);
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
    panel.setBackground(new Color(230, 240, 255));
    JTextArea textArea = new JTextArea(message);
    textArea.setFont(new Font("Arial", Font.BOLD, 14));
    textArea.setEditable(false);
    textArea.setFocusable(false);
    textArea.setLineWrap(true);
    textArea.setWrapStyleWord(true);
    textArea.setPreferredSize(new Dimension(300, 100));
    panel.add(textArea, BorderLayout.CENTER);

    dialog.setContentPane(panel);
    dialog.pack();
    dialog.setLocationRelativeTo(parent);

    dialog.setVisible(true);

    new Timer(durationMillis, e -> dialog.dispose()).start();
}



}

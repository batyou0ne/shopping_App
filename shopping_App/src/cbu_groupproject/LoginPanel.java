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

public class LoginPanel extends JPanel {

    private JTextField usernameField = new JTextField(15);
    private JPasswordField passwordField = new JPasswordField(15);
    private JFrame frame;
    private JPanel mainPanel;

    private JButton loginBtn = new JButton("Login");

    private Runnable loginSuccRun;

     public LoginPanel(JFrame frame, JPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.frame = frame;

        setLayout(new GridBagLayout());
        GridBagConstraints viewEdit = new GridBagConstraints();
        viewEdit.insets = new Insets(5, 5, 5, 5);
        viewEdit.fill = GridBagConstraints.HORIZONTAL;

        viewEdit.gridx = 0;
        viewEdit.gridy = 0;
        add(new JLabel("Username:"), viewEdit);
        viewEdit.gridx = 1;
        add(usernameField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 1;
        add(new JLabel("Password:"), viewEdit);
        viewEdit.gridx = 1;
        add(passwordField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 2;
        viewEdit.gridwidth = 2;
        viewEdit.anchor = GridBagConstraints.CENTER;
        add(loginBtn, viewEdit);

        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        loginBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (DatabaseConnection.loginUser(username, password)) {
                User loggedInUser = DatabaseConnection.getUserByUsername(username);
                if (loggedInUser != null) {
                    MainPage.setCurrentUser(loggedInUser);

                    frame.setContentPane(new ShopPanel(frame, () -> {
                        frame.setContentPane(mainPanel);
                        frame.revalidate();
                        frame.repaint();
                    }));
                    frame.revalidate();
                    frame.repaint();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
            }
        });

    }

    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }
}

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
import java.text.SimpleDateFormat;
import java.util.Date;

public class RegisterPanel extends JPanel {

    private JFrame frame;

    private JTextField usernameField = new JTextField(20);
    private JTextField nameField = new JTextField(20);
    private JTextField surnameField = new JTextField(20);
    private JTextField bdayField = new JTextField(20);
    private JPasswordField passwordField = new JPasswordField(20);
    private JTextField emailField = new JTextField(20);
    private JTextField homeAddressField = new JTextField(20);
    private JTextField workAddressField = new JTextField(20);
    private JTextField ccNumField = new JTextField(20);
    private JTextField ccExpDateField = new JTextField(20);
    private JTextField ccCvvField = new JTextField(20);

    private JButton registerBtn = new JButton("Register");

    public RegisterPanel(JFrame frame) {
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
        add(new JLabel("Name:"), viewEdit);
        viewEdit.gridx = 1;
        add(nameField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 2;
        add(new JLabel("Surname:"), viewEdit);
        viewEdit.gridx = 1;
        add(surnameField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 3;
        add(new JLabel("Date of Birth (dd-mm-yyyy):"), viewEdit);
        viewEdit.gridx = 1;
        add(bdayField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 4;
        add(new JLabel("Password:"), viewEdit);
        viewEdit.gridx = 1;
        add(passwordField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 5;
        add(new JLabel("Email:"), viewEdit);
        viewEdit.gridx = 1;
        add(emailField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 6;
        add(new JLabel("Home Address:"), viewEdit);
        viewEdit.gridx = 1;
        add(homeAddressField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 7;
        add(new JLabel("Work Address:"), viewEdit);
        viewEdit.gridx = 1;
        add(workAddressField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 9;
        add(new JLabel("Credit Card Number:"), viewEdit);
        viewEdit.gridx = 1;
        add(ccNumField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 11;
        add(new JLabel("Credit Card Expiration Date (mm-yyyy):"), viewEdit);
        viewEdit.gridx = 1;
        add(ccExpDateField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 10;
        add(new JLabel("CVV:"), viewEdit);
        viewEdit.gridx = 1;
        add(ccCvvField, viewEdit);

        viewEdit.gridx = 0;
        viewEdit.gridy = 12;
        viewEdit.gridwidth = 2;
        viewEdit.anchor = GridBagConstraints.CENTER;
        add(registerBtn, viewEdit);

        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        ccNumField.addFocusListener(new FocusAdapter() {
                    @Override
                    public void focusLost(FocusEvent e) {
                        String text = ccNumField.getText();
                        if (text.length() != 16) {
                            JOptionPane.showMessageDialog(frame, "Please enter a valid 16-digit credit card number!");
                            ccNumField.requestFocus();
                        }
                    }
                });
        ccCvvField.addFocusListener(new FocusAdapter() {
                    @Override
                    public void focusLost(FocusEvent e) {
                        String text = ccCvvField.getText();
                        if (text.length() != 3) {
                            JOptionPane.showMessageDialog(frame, "Please enter a valid 3-digit CVV!");
                            ccCvvField.requestFocus();
                        }
                    }
                });

        registerBtn.addActionListener(e -> {
            try {
                String username = usernameField.getText();
                String name = nameField.getText();
                String surname = surnameField.getText();

                String bdateText = bdayField.getText();
                Date bdate = new SimpleDateFormat("dd-MM-yyyy").parse(bdateText);

                String password = new String(passwordField.getPassword());
                String email = emailField.getText();
                String homeAddress = homeAddressField.getText();
                String workAddress = workAddressField.getText();

                String ccNum = ccNumField.getText();
                String ccExpDate = ccExpDateField.getText();
                Date ccExpDateText = new SimpleDateFormat("MM-yyyy").parse(ccExpDate);
                String ccCvv = ccCvvField.getText();
                
                CreditCard creditCard = new CreditCard(ccNum, name + " " + surname, ccExpDate, ccCvv);
                
                User user = new User(username, name, surname, bdate, password, email, homeAddress, workAddress, creditCard);

                boolean success = DatabaseConnection.registerUser(user);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Registration successful!");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Registration failed. Username may already exist.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input or error: " + ex.getMessage());
            }
        });
    }

    private void clearFields() {
        usernameField.setText("");
        nameField.setText("");
        surnameField.setText("");
        bdayField.setText("");
        passwordField.setText("");
        emailField.setText("");
        homeAddressField.setText("");
        workAddressField.setText("");
        ccNumField.setText("");
        ccExpDateField.setText("");
        ccCvvField.setText("");
    }
}

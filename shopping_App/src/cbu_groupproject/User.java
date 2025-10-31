/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cbu_groupproject;

/**
 *
 * @author batu
 */
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class User {

    private CreditCard creditCard;

    private String username;
    private String name;
    private String surname;
    private Date bday;
    private String password;
    private String email;
    private String homeAddress;
    private String workAddress;

    private List<Product> orderedProducts;
    private List<Product> favoriteProducts;

    public User(String username, String name, String surname, Date bday, String password, String email,
            String homeAddress, String workAddress, CreditCard creditCard, List<Product> orderedProducts,
            List<Product> favoriteProducts) {
        super();
        this.username = username;
        this.name = name;
        this.surname = surname;
        this.bday = bday;
        this.password = password;
        this.email = email;
        this.homeAddress = homeAddress;
        this.workAddress = workAddress;
        this.creditCard = creditCard;

        this.orderedProducts = orderedProducts;
        this.favoriteProducts = favoriteProducts;

    }

    public User(String username, String name, String surname, Date bday, String password, String email,
            String homeAddress, String workAddress, CreditCard creditCard) {
        this(username, name, surname, bday, password, email, homeAddress, workAddress, creditCard,
                new ArrayList<>(), new ArrayList<>());
    }

    public void orderProduct(Product prod) {
        orderedProducts.add(prod);
        System.out.println(name + " ordered: " + prod.getProductName()
                + " - (Stock: " + prod.getProductStockNumber() + ")");
    }

    public List<Product> getOrderedProducts() {
        return orderedProducts;
    }

    public void addFavoriteProduct(Product prod) {
        if (DatabaseConnection.isProductInFavorites(this.username, prod.getProductName())) {
            System.out.println(prod.getProductName() + " is already in your favorites!");
            return;
        }

        favoriteProducts.add(prod);
        DatabaseConnection.addFavoriteProduct(this.username, prod.getProductName());
        System.out.println(prod.getProductName() + " added to favorites.");
    }

    public List<Product> getFavoriteProducts() {
        return favoriteProducts;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public Date getDateOfBirth() {
        return bday;
    }

    public void setDateOfBirth(Date bday) {
        this.bday = bday;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public String getWorkAddress() {
        return workAddress;
    }

    public void setWorkAddress(String workAddress) {
        this.workAddress = workAddress;
    }

    public CreditCard getCreditCard() {
        return creditCard;
    }

    public void setCreditCard(CreditCard creditCard) {
        this.creditCard = creditCard;
    }

}

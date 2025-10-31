/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cbu_groupproject;

import java.util.Date;

/**
 *
 * @author batu
 */
public class Order {

    private User user;
    private Product prod;
    private CreditCard cC;
    private Date ordDate;
    private int quant;

    public Order(User user, Product prod, CreditCard cC, int quant) {
        this.user = user;
        this.prod = prod;
        this.cC = cC;
        this.quant = quant;
        this.ordDate = new Date();
    }

    public boolean processOrder() {
    if (prod.checkStock(quant)) {
        prod.reduceStock(quant);
        user.orderProduct(prod);
        return true;
    }
    return false;
}

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Product getProduct() {
        return prod;
    }

    public void setProduct(Product prod) {
        this.prod = prod;
    }

    public CreditCard getCreditCard() {
        return cC;
    }

    public void setCreditCard(CreditCard cC) {
        this.cC = cC;
    }

    public Date getOrderDate() {
        return ordDate;
    }

    public void setOrderDate(Date ordDate) {
        this.ordDate = ordDate;
    }

    public int getQuantity() {
        return quant;
    }

    public void setQuantity(int quant) {
        this.quant = quant;
    }
}

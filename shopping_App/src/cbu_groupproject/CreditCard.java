/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cbu_groupproject;

/**
 *
 * @author batu
 */
public class CreditCard {
    private String cardNum;
    private String cardOwner;
    private String expDate;
    private String cvv;

    public CreditCard(String cardNum, String cardOwner, String expDate,String cvv) {
        this.cardNum = cardNum;
        this.cardOwner = cardOwner;
        this.expDate = expDate;
        this.cvv=cvv;
    }
    
    public String getCardNumber() {
        return cardNum;
    }

    public String getCardHolder() {
        return cardOwner;
    }

    public String getExpiryDate() {
        return expDate;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCardNumber(String cardNum) {
        this.cardNum = cardNum;
    }

    public void setCardHolder(String cardOwner) {
        this.cardOwner = cardOwner;
    }

    public void setExpiryDate(String expDate) {
        this.expDate = expDate;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }
    
}


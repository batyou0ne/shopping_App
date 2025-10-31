/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cbu_groupproject;

/**
 *
 * @author batu
 */
public class Cart {

    public static java.util.List<Product> prodsInCart = new java.util.ArrayList<>();

    public static void addProduct(Product product) {
        prodsInCart.add(product);
    }
}

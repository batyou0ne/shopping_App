/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cbu_groupproject;

/**
 *
 * @author batu
 */
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.List;

public class TestClass {
    
    public static void main(String[] args) {
        try {
            System.out.println("*** Starting Tests ***\n");
            
            System.out.println("Test 1: User Creation");
            Date bday = new SimpleDateFormat("dd-MM-yyyy").parse("01-01-1990");
            Date ccExpDate = new SimpleDateFormat("MM-yyyy").parse("12-2025");
            
            CreditCard cC = new CreditCard("1234567890123456", "Test User", "12-2025", "123");
            User user = new User("testuser", "Test", "User", bday, "password123", 
                               "test@email.com", "Home Address", "Work Address", cC);
            
            System.out.println("User created: " + user.getUsername());
            System.out.println("Credit card info: " + cC.getCardNumber());
            System.out.println("Test 1 Successful!\n");
            
            System.out.println("Test 2: Product Creation");
            Product prod = new Product("Test Product", 100.0, "/path/to/image", 
                                       "Red", "Electronics", 10, 1000, "Test Description");
            
            System.out.println("Product created: " + prod.getProductName());
            System.out.println("Initial stock amount: " + prod.getProductStockNumber());
            System.out.println("Test 2 Successful!\n");
            
            System.out.println("Test 3: Stock Check");
            System.out.println("Stock check for 5 items: " + prod.checkStock(5));
            System.out.println("Stock check for 15 items: " + prod.checkStock(15));
            System.out.println("Test 3 Successful!\n");
            
            System.out.println("Test 4: Order Process");
            Order order = new Order(user, prod, cC, 5);
            boolean orderResult = order.processOrder();
            
            System.out.println("Order result: " + orderResult);
            System.out.println("Stock before order: 10");
            System.out.println("Stock after order: " + prod.getProductStockNumber());
            System.out.println("Stock reduced by: " + (10 - prod.getProductStockNumber()));
            System.out.println("Test 4 Successful!\n");
            
            System.out.println("Test 5: Add to Favorites");
            user.addFavoriteProduct(prod);
            System.out.println("Product added to favorites: " + prod.getProductName());
            
            System.out.println("\nUser's Favorite Products:");
            List<Product> favorites = user.getFavoriteProducts();
            for (Product favProd : favorites) {
                System.out.println("- " + favProd.getProductName() + 
                                 " (Price: $" + favProd.getProductPrice() + ")");
            }
            System.out.println("Test 5 Successful!\n");
            
            System.out.println("Test 6: Display Ordered Products");
            System.out.println("\nUser's Order History:");
            List<Product> orderedProds = user.getOrderedProducts();
            for (Product orderedProd : orderedProds) {
                System.out.println("- " + orderedProd.getProductName() + 
                                 " (Price: $" + orderedProd.getProductPrice() + ")");
            }
            System.out.println("Test 6 Successful!\n");
            
            System.out.println("Test 7: Multiple Orders");
            Product product2 = new Product("Second Product", 200.0, "/path/to/image2", 
                                        "Blue", "Electronics", 8, 1500, "Second Description");
            
            Order order2 = new Order(user, product2, cC, 3);
            order2.processOrder();
            
            System.out.println("\nUpdated Order History:");
            orderedProds= user.getOrderedProducts();
            for (Product orderedProduct : orderedProds) {
                System.out.println("- " + orderedProduct.getProductName() + 
                                 " (Price: $" + orderedProduct.getProductPrice() + ")");
            }
            System.out.println("Test 7 Successful!\n");
            
            System.out.println("=== All Tests Completed ===");
            
        } catch (Exception e) {
            System.out.println("Error during testing: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
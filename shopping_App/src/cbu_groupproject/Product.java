/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cbu_groupproject;

/**
 *
 * @author batu
 */
public class Product {

    private String name;
    private double price;
    private String imgPath;
    private String color;
    private String category;
    private int stockNum;
    private int weight;
    private String descInfo;

    public Product(String name, double price, String imgPath, String color, String category, int stockNum, int weight, String descInfo) {
        this.name = name;
        this.price = price;
        this.imgPath = imgPath;
        this.color = color;
        this.category = category;
        this.stockNum = stockNum;
        this.weight = weight;
        this.descInfo = descInfo;
    }

    public static Product[] products = {
        new Product("Laptop", 350, "/cbu_groupproject/resources/laptop.png", "Gray", "Electronics", 10, 2500, "High-performance laptop for work and gaming."),
        new Product("Running Shoes", 75, "/cbu_groupproject/resources/shoe.jpg", "Black", "Footwear", 15, 800, "Comfortable running shoes with great grip."),
        new Product("Bluetooth Speaker", 40, "/cbu_groupproject/resources/speaker.jpeg", "Blue", "Electronics", 20, 500, "Portable speaker with rich sound."),
        new Product("Office Chair", 120, "/cbu_groupproject/resources/chair.jpeg", "Black", "Furniture", 8, 10000, "Ergonomic chair with lumbar support."),
        new Product("Smartphone", 800, "/cbu_groupproject/resources/phoneimg.png", "White", "Electronics", 12, 400, "Latest model smartphone with AMOLED display."),
        new Product("Backpack", 45, "/cbu_groupproject/resources/backpack.jpeg", "Green", "Accessories", 25, 1000, "Durable backpack with laptop compartment."),
        new Product("Coffee Maker", 65, "/cbu_groupproject/resources/coffeemaker.jpeg", "Silver", "Home Appliances", 7, 3000, "Brews perfect coffee every morning."),
        new Product("T-Shirt", 20, "/cbu_groupproject/resources/tshirt.jpeg", "Red", "Clothing", 30, 300, "100% cotton casual t-shirt."),
        new Product("Wireless Headphones", 150, "/cbu_groupproject/resources/headphones.jpeg", "Black", "Electronics", 10, 250, "Noise-cancelling over-ear headphones."),
        new Product("Book - Java Programming", 35, "/cbu_groupproject/resources/book_java.jpeg", "Blue", "Books", 50, 800, "Comprehensive guide to Java programming."),
        new Product("Tablet", 300, "/cbu_groupproject/resources/tablet.jpeg", "Black", "Electronics", 14, 500, "Lightweight tablet with long battery life."),
        new Product("Blender", 55, "/cbu_groupproject/resources/blender.jpeg", "White", "Home Appliances", 9, 2500, "Multi-speed kitchen blender."),
        new Product("Winter Jacket", 90, "/cbu_groupproject/resources/jacket.jpeg", "Navy", "Clothing", 10, 1500, "Warm and water-resistant winter jacket."),
        new Product("Gaming Mouse", 60, "/cbu_groupproject/resources/mouse.jpeg", "RGB", "Electronics", 18, 300, "High DPI gaming mouse with LED lights."),
        new Product("Water Bottle", 15, "/cbu_groupproject/resources/bottle.jpeg", "Transparent", "Accessories", 40, 200, "Reusable water bottle with filter."),
        new Product("Smartwatch", 180, "/cbu_groupproject/resources/smartwatch.jpeg", "Black", "Electronics", 6, 150, "Track fitness, sleep, and notifications."),
        new Product("Yoga Mat", 25, "/cbu_groupproject/resources/yogamat.jpeg", "Purple", "Sports", 20, 1200, "Non-slip yoga mat for exercises."),
        new Product("Desk Lamp", 30, "/cbu_groupproject/resources/lampe.jpeg", "White", "Furniture", 11, 700, "Adjustable LED desk lamp."),
        new Product("Sunglasses", 35, "/cbu_groupproject/resources/sunglasses.jpeg", "Black", "Accessories", 22, 150, "UV protection sunglasses."),
        new Product("Sneakers", 60, "/cbu_groupproject/resources/sneakers.jpeg", "White", "Footwear", 13, 850, "Stylish and comfortable sneakers."),
        new Product("Monitor", 200, "/cbu_groupproject/resources/monitor.jpeg", "Black", "Electronics", 5, 3500, "Full HD 24-inch monitor."),
        new Product("Microwave Oven", 110, "/cbu_groupproject/resources/microwave.jpeg", "Silver", "Home Appliances", 4, 12000, "800W microwave with grill function."),
        new Product("Electric Kettle", 30, "/cbu_groupproject/resources/kettle.jpeg", "Red", "Home Appliances", 10, 1500, "Quick-boil electric kettle."),
        new Product("Baseball Cap", 18, "/cbu_groupproject/resources/cap.jpeg", "Blue", "Accessories", 30, 200, "Adjustable and breathable cap."),
        new Product("Keyboard", 45, "/cbu_groupproject/resources/keyboard.jpeg", "Black", "Electronics", 16, 600, "Mechanical keyboard with RGB lighting."),
        new Product("Toaster", 35, "/cbu_groupproject/resources/toaster.jpeg", "Chrome", "Home Appliances", 7, 2500, "Two-slice toaster with timer."),
        new Product("Washing Machine", 400, "/cbu_groupproject/resources/washingmachine.jpeg", "White", "Home Appliances", 2, 30000, "Front-load washing machine."),
        new Product("Notebook", 5, "/cbu_groupproject/resources/notebook.jpeg", "Green", "Books", 100, 400, "Lined notebook for daily notes."),
        new Product("Fan", 60, "/cbu_groupproject/resources/fan.jpeg", "White", "Home Appliances", 5, 4500, "Table fan with 3 speed settings."),
        new Product("Action Camera", 250, "/cbu_groupproject/resources/camera.jpeg", "Black", "Electronics", 6, 300, "4K waterproof action camera."),
        new Product("Pillow", 20, "/cbu_groupproject/resources/pillow.jpeg", "White", "Furniture", 25, 800, "Soft and breathable pillow for better sleep."),
        new Product("Hoodie", 50, "/cbu_groupproject/resources/hoodie.jpeg", "Gray", "Clothing", 18, 1100, "Cozy cotton hoodie with front pocket."),
        new Product("Electric Drill", 90, "/cbu_groupproject/resources/drill.jpeg", "Yellow", "Tools", 8, 3000, "Powerful drill for home projects."),
        new Product("Desk Organizer", 22, "/cbu_groupproject/resources/organizer.jpeg", "Brown", "Office Supplies", 30, 600, "Keep your desk neat and tidy."),
        new Product("Earbuds", 70, "/cbu_groupproject/resources/earbuds.jpeg", "White", "Electronics", 12, 100, "Wireless earbuds with charging case."),
        new Product("Digital Watch", 40, "/cbu_groupproject/resources/digitalwatch.jpeg", "Black", "Accessories", 14, 250, "Stylish and functional watch.")

    };

    public String getProductImagePath() {
        return imgPath;
    }

    public void setProductImagePath(String imgPath) {
        this.imgPath = imgPath;
    }

    public String getProductName() {
        return name;
    }

    public void setProductName(String name) {
        this.name = name;
    }

    public double getProductPrice() {
        return price;
    }

    public void setProductPrice(double price) {
        this.price = price;
    }

    public String getProductColor() {
        return color;
    }

    public void setProductColor(String color) {
        this.color = color;
    }

    public String getProductCategory() {
        return category;
    }

    public void setProductCategory(String category) {
        this.category = category;
    }

    public int getProductStockNumber() {
        return stockNum;
    }

    public void setProductStockNumber(int stockNum) {
        this.stockNum = stockNum;
    }

    public int getProductWeight() {
        return weight;
    }

    public void setProductPrice(int weight) {
        this.weight = weight;
    }

    public String getProductDescriptionInfo() {
        return descInfo;
    }

    public void setProductDescriptionInfo(String descInfo) {
        this.descInfo = descInfo;
    }

    public boolean reduceStock(int quantity) {
        if (stockNum >= quantity) {
            stockNum -= quantity;
            return true;
        }
        return false;
    }

    public boolean checkStock(int quantity) {
        return stockNum >= quantity;
    }
}

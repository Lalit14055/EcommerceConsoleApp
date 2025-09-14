import java.util.*;

// Product class
class Product {
    private int id;
    private String name;
    private double price;
    private int quantityAvailable;

    public Product(int id, String name, double price, int quantityAvailable) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantityAvailable = quantityAvailable;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantityAvailable() { return quantityAvailable; }

    public void reduceQuantity(int qty) {
        this.quantityAvailable -= qty;
    }

    @Override
    public String toString() {
        return id + ". " + name + " - $" + price + " (Stock: " + quantityAvailable + ")";
    }
}

// CartItem class
class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getTotalPrice() { return product.getPrice() * quantity; }

    @Override
    public String toString() {
        return product.getName() + " x " + quantity + " = $" + getTotalPrice();
    }
}

// ShoppingCart class
class ShoppingCart {
    private List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int qty) {
        items.add(new CartItem(product, qty));
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("\nYour Cart:");
        for (CartItem item : items) {
            System.out.println(item);
        }
        System.out.println("Total: $" + calculateTotal());
    }

    public double calculateTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void clearCart() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}

// Store class
class Store {
    private List<Product> products = new ArrayList<>();

    public Store() {
        products.add(new Product(1, "Laptop", 55000, 5));
        products.add(new Product(2, "Smartphone", 25000, 10));
        products.add(new Product(3, "Headphones", 2000, 15));
        products.add(new Product(4, "Smartwatch", 5000, 7));
    }

    public void listProducts() {
        System.out.println("\nAvailable Products:");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public Product findProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Store store = new Store();
        ShoppingCart cart = new ShoppingCart();

        while (true) {
            System.out.println("\n===== E-Commerce Menu =====");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> store.listProducts();
                case 2 -> {
                    store.listProducts();
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    Product p = store.findProductById(id);
                    if (p == null) {
                        System.out.println("Invalid product ID.");
                    } else {
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();
                        if (qty <= 0 || qty > p.getQuantityAvailable()) {
                            System.out.println("Invalid quantity.");
                        } else {
                            cart.addItem(p, qty);
                            p.reduceQuantity(qty);
                            System.out.println("Added to cart!");
                        }
                    }
                }
                case 3 -> cart.viewCart();
                case 4 -> {
                    if (cart.isEmpty()) {
                        System.out.println("Your cart is empty. Add items first!");
                    } else {
                        cart.viewCart();
                        System.out.print("Proceed to checkout? (yes/no): ");
                        String confirm = sc.next();
                        if (confirm.equalsIgnoreCase("yes")) {
                            System.out.println("Payment Successful! Thank you for shopping.");
                            cart.clearCart();
                        }
                    }
                }
                case 5 -> {
                    System.out.println("Thank you for visiting! Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }
}

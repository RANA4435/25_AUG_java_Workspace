
package com.main.project;

import java.util.Scanner;
import java.util.List;

import com.ecommerce.model.Product;
import com.ecommerce.model.Customer;
import com.ecommerce.model.CartItem;
import com.ecommerce.model.Order;

import com.ecommerce.productrepository.ProductRepository;
import com.ecommerce.productrepository.CustomerRepository;
import com.ecommerce.productrepository.OrderRepository;

import com.ecommerce.productservice.ProductService;
import com.ecommerce.productservice.CustomerService;
import com.ecommerce.productservice.CartService;
import com.ecommerce.productservice.OrderService;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    // Shared repositories
    static ProductRepository productRepository =
            new ProductRepository();

    static CustomerRepository customerRepository =
            new CustomerRepository();

    static OrderRepository orderRepository =
            new OrderRepository();

    // Service objects
    static ProductService productService =
            new ProductService(productRepository);

    static CustomerService customerService =
            new CustomerService(customerRepository);

    static CartService cartService =
            new CartService(productRepository);

    static OrderService orderService =
            new OrderService(
                    orderRepository,
                    productRepository,
                    customerRepository
            );

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("       E-COMMERCE APPLICATION");
            System.out.println("====================================");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Guest");
            System.out.println("4. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    customerMenu();
                    break;

                case 2:
                    adminMenu();
                    break;

                case 3:
                    guestMenu();
                    break;

                case 4:
                    System.out.println("Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }

    // =========================================
    // CUSTOMER MENU
    // =========================================

    public static void customerMenu() {

        int choice;

        do {
            System.out.println("\n========== CUSTOMER MENU ==========");
            System.out.println("1. Register Customer");
            System.out.println("2. View Customer Details");
            System.out.println("3. Update Address");
            System.out.println("4. Add Product To Cart");
            System.out.println("5. View Cart");
            System.out.println("6. Remove Product From Cart");
            System.out.println("7. Place Order");
            System.out.println("8. View My Orders");
            System.out.println("9. Cancel Order");
            System.out.println("10. Back");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    executeSafely(() -> {

                        int id = readInt("Enter Customer ID: ");
                        String name = readText("Enter Name: ");
                        String email = readText("Enter Email: ");
                        String mobile = readText("Enter Mobile: ");
                        String address = readText("Enter Address: ");

                        Customer customer = new Customer(
                                id, name, email, mobile, address);

                        customerService.registerCustomer(customer);
                    });
                    break;

                case 2:
                    executeSafely(() -> {

                        int id = readInt("Enter Customer ID: ");

                        Customer customer =
                                customerService.searchCustomerById(id);

                        System.out.println(customer);
                    });
                    break;

                case 3:
                    executeSafely(() -> {

                        int id = readInt("Enter Customer ID: ");
                        String address = readText("Enter New Address: ");

                        customerService.updateCustomerAddress(
                                id, address);
                    });
                    break;

                case 4:
                    executeSafely(() -> {

                        int customerId =
                                readInt("Enter Customer ID: ");

                        int productId =
                                readInt("Enter Product ID: ");

                        int quantity =
                                readInt("Enter Quantity: ");

                        cartService.addToCart(
                                customerId, productId, quantity);
                    });
                    break;

                case 5:
                    executeSafely(() -> {

                        int customerId =
                                readInt("Enter Customer ID: ");

                        cartService.viewCart(customerId);
                    });
                    break;

                case 6:
                    executeSafely(() -> {

                        int customerId =
                                readInt("Enter Customer ID: ");

                        int productId =
                                readInt("Enter Product ID: ");

                        cartService.removeFromCart(
                                customerId, productId);
                    });
                    break;

                case 7:
                    executeSafely(() -> {

                        int customerId =
                                readInt("Enter Customer ID: ");

                        List<CartItem> items =
                                cartService.getCartItems(customerId);

                        Order order =
                                orderService.placeOrder(
                                        customerId, items);

                        cartService.clearCart(customerId);

                        System.out.println(
                                "Order placed successfully!");

                        System.out.println(order);
                    });
                    break;

                case 8:
                    executeSafely(() -> {

                        int customerId =
                                readInt("Enter Customer ID: ");

                        orderService.viewCustomerOrders(customerId);
                    });
                    break;

                case 9:
                    executeSafely(() -> {

                        int orderId =
                                readInt("Enter Order ID: ");

                        orderService.cancelOrder(orderId);
                    });
                    break;

                case 10:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 10);
    }

    // =========================================
    // ADMIN MENU
    // =========================================

    public static void adminMenu() {

        int choice;

        do {
            System.out.println("\n============ ADMIN MENU ============");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product Price");
            System.out.println("5. Update Product Quantity");
            System.out.println("6. Delete Product");
            System.out.println("7. View All Customers");
            System.out.println("8. View All Orders");
            System.out.println("9. Back");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    executeSafely(() -> {

                        int id = readInt("Enter Product ID: ");
                        String name = readText("Enter Product Name: ");
                        String category = readText("Enter Category: ");
                        double price = readDouble("Enter Price: ");
                        int quantity = readInt("Enter Quantity: ");
                        String brand = readText("Enter Brand: ");

                        Product product = new Product(
                                id, name, category,
                                price, quantity, brand);

                        productService.addProduct(product);
                    });
                    break;

                case 2:
                    executeSafely(() ->
                            productService.viewAllProducts());
                    break;

                case 3:
                    executeSafely(() -> searchProductMenu());
                    break;

                case 4:
                    executeSafely(() -> {

                        int id = readInt("Enter Product ID: ");
                        double price = readDouble("Enter New Price: ");

                        productService.updateProductPrice(id, price);
                    });
                    break;

                case 5:
                    executeSafely(() -> {

                        int id = readInt("Enter Product ID: ");
                        int quantity =
                                readInt("Enter New Quantity: ");

                        productService.updateProductQuantity(
                                id, quantity);
                    });
                    break;

                case 6:
                    executeSafely(() -> {

                        int id = readInt("Enter Product ID: ");

                        productService.deleteProduct(id);
                    });
                    break;

                case 7:
                    executeSafely(() ->
                            customerService.viewAllCustomers());
                    break;

                case 8:
                    executeSafely(() ->
                            orderService.viewAllOrders());
                    break;

                case 9:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);
    }

    // =========================================
    // PRODUCT SEARCH MENU
    // =========================================

    public static void searchProductMenu() {

        System.out.println("\n========== SEARCH PRODUCT ==========");
        System.out.println("1. Search By ID");
        System.out.println("2. Search By Name");
        System.out.println("3. Search By Category");
        System.out.println("4. Search By Brand");

        int choice = readInt("Enter your choice: ");

        switch (choice) {

            case 1:
                int id = readInt("Enter Product ID: ");
                System.out.println(
                        productService.searchProductById(id));
                break;

            case 2:
                String name = readText("Enter Product Name: ");
                System.out.println(
                        productService.searchProductByName(name));
                break;

            case 3:
                String category = readText("Enter Category: ");
                System.out.println(
                        productService.searchProductByCategory(category));
                break;

            case 4:
                String brand = readText("Enter Brand: ");
                System.out.println(
                        productService.searchProductByBrand(brand));
                break;

            default:
                System.out.println("Invalid search choice!");
        }
    }

    // =========================================
    // GUEST MENU
    // =========================================

    public static void guestMenu() {

        int choice;

        do {
            System.out.println("\n============= GUEST MENU =============");
            System.out.println("1. View All Products");
            System.out.println("2. Search Product By Name");
            System.out.println("3. Search Product By Category");
            System.out.println("4. Search Product By Brand");
            System.out.println("5. Back");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    executeSafely(() ->
                            productService.viewAllProducts());
                    break;

                case 2:
                    executeSafely(() -> {

                        String name =
                                readText("Enter Product Name: ");

                        System.out.println(
                                productService.searchProductByName(name));
                    });
                    break;

                case 3:
                    executeSafely(() -> {

                        String category =
                                readText("Enter Category: ");

                        System.out.println(
                                productService.searchProductByCategory(
                                        category));
                    });
                    break;

                case 4:
                    executeSafely(() -> {

                        String brand =
                                readText("Enter Brand: ");

                        System.out.println(
                                productService.searchProductByBrand(brand));
                    });
                    break;

                case 5:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // =========================================
    // INPUT METHODS
    // =========================================

    public static int readInt(String message) {

        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }

    public static double readDouble(String message) {

        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    public static String readText(String message) {

        System.out.print(message);
        return sc.nextLine().trim();
    }

    // =========================================
    // EXCEPTION HANDLING
    // =========================================

    public static void executeSafely(Runnable task) {

        try {
            task.run();

        } catch (RuntimeException e) {

            System.out.println("Operation failed: " + e.getMessage());
        }
    }
}

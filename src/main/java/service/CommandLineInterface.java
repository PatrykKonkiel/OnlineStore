package service;

import entity.CartItem;
import entity.Client;
import entity.Order;
import entity.Product;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Scanner;

@RequiredArgsConstructor
public class CommandLineInterface {
    private final ProductService productService;
    private final CartService cartService;
    private final OrderProcessor orderProcessor;
    private final Scanner scanner = new Scanner(System.in);
    private long nextOrderId = 1;
    private Client client;

    public void start() {
        int choice = readChoice();
        while (choice != 0) {
            options(choice);
            choice = readChoice();
        }
    }

    private int readChoice() {
        System.out.println("""
                1.Show products
                2.Add to cart
                3.Show cart
                4.Remove from cart
                5.Place order
                0.Exit
                """);
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            return -1;
        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    private void options(int choice) {
        try {
            switch (choice) {
                case 1 -> showProducts();
                case 2 -> addToCart();
                case 3 -> showCart();
                case 4 -> removeFromCart();
                case 5 -> placeOrder();
                default -> System.out.println("Chose from listed options");
            }
        } catch (NumberFormatException e) {
            System.out.println("Input need to be number");
        } catch (IllegalArgumentException e) {
            System.out.printf("Error: " + e.getMessage());
        }
    }

    private void showProducts() {
        List<Product> products = productService.getAll();
        if (products.isEmpty()) {
            throw new IllegalArgumentException("There is no products");
        }
        products.stream().map(product -> "Id " + product.getId()
                        + " Name:" + product.getName() + " Available quantity:" + product.getAvailableQuantity())
                .forEach(System.out::println);
    }

    private void addToCart() {
        System.out.println("Enter product id");
        long id = scanner.nextLong();
        System.out.print("Enter quantity u want to buy");
        int quantity = scanner.nextInt();
        cartService.addToCart(id, quantity);
        System.out.println("Added to cart");
    }

    private void showCart() {
        List<CartItem> cartItems = cartService.viewCart();
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty");
        }
        cartItems.stream().map(cartItem -> "Id" + cartItem.getProduct().getId() + " Name:" + cartItem.getProduct().getName()
                + " Quantity:" + cartItem.getQuantity()).forEach(System.out::println);
        System.out.println("Total: " + cartService.getTotalPrice() + "zł");
    }

    private void removeFromCart() {
        System.out.println("Enter product id");
        long id = scanner.nextLong();
        cartService.removeFromCart(id);
        System.out.println("Product have been remove from cart");
    }

    private void placeOrder() {
        if (cartService.viewCart().isEmpty()) {
            System.out.println("Cart is empty");
        }
        if (client == null) {
            client = readClientData();
        }
        Order order = cartService.placeOrder(nextOrderId, client);
        nextOrderId++;
        System.out.println("Order has been placed with order number: " + order.getId());
        System.out.println(orderProcessor.generateInvoice(order));
    }

    private Client readClientData() {
        System.out.println("Enter your name");
        String name = scanner.nextLine();
        System.out.println("Enter your last name");
        String lastName = scanner.nextLine();
        System.out.println("Enter your email");
        String email = scanner.nextLine();
        System.out.print("Enter your address");
        String address = scanner.nextLine();
        return new Client(name, lastName, email, address);
    }
}

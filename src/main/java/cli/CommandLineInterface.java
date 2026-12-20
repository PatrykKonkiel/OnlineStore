package cli;

import exception.EmptyCartException;
import exception.EmptyProductListException;
import exception.ShopException;
import model.*;
import lombok.RequiredArgsConstructor;
import service.CartService;
import service.OrderProcessor;
import service.ProductFacade;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.IntStream;

@RequiredArgsConstructor
public class CommandLineInterface {
    private final ProductFacade productFacade;
    private final CartService cartService;
    private final OrderProcessor orderProcessor;
    private final Scanner scanner = new Scanner(System.in);
    private final AtomicLong nextOrderId = new AtomicLong(0);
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
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("Input need to be number");
        } catch (ShopException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }

    private void showProducts() {
        List<Product> products = productFacade.getAll();
        if (products.isEmpty()) {
            throw new EmptyProductListException();
        }
        products.stream().map(product -> product.getClass().getSimpleName() + " Id: " + product.getId()
                        + " Name: " + product.getName() + " Available quantity: " + product.getAvailableQuantity())
                .forEach(System.out::println);
    }

    private void addToCart() {
        Class<? extends Product> type = null;
        while (type == null) {
            System.out.println(""" 
                    Chose asset type:
                    1 - Computer
                    2 - Smartphone
                    3 - Electronics
                    0 - Back
                    """);
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 0) {
                return;
            }
            type = choseAsset(choice);
        }
        System.out.println("Enter product id");
        long id = scanner.nextLong();
        System.out.println("Enter quantity u want to buy:");
        int quantity = scanner.nextInt();
        scanner.nextLine();
        cartService.addToCart(type, id, quantity);
        System.out.println("Added to cart");
    }

    private Class<? extends Product> choseAsset(int choice) {
        return switch (choice) {
            case 1 -> Computer.class;
            case 2 -> Smartphone.class;
            case 3 -> Electronics.class;
            default -> {
                System.out.println("Chose from listed options");
                yield null;
            }
        };
    }

    private void showCart() {
        List<CartItem> cartItems = cartService.viewCart();
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty");
        }
        IntStream.range(0, cartItems.size()).mapToObj(index -> (index + 1)
                        + ". " + cartItems.get(index).getClass().getSimpleName()
                        + " Name:" + cartItems.get(index).getProduct().getName()
                        + " Quantity:" + cartItems.get(index).getQuantity())
                .forEach(System.out::println);
        System.out.println("Total: " + cartService.getTotalPrice() + "zł");
    }

    private void removeFromCart() {
        List<CartItem> cartItems = cartService.viewCart();
        if (cartItems.isEmpty()) {
            throw new EmptyCartException();
        }
        AtomicInteger number = new AtomicInteger(1);
        cartItems.stream().map(cartItem -> number.getAndIncrement() + "." + cartItem).forEach(System.out::println);
        System.out.println("Enter product on list or 0 to go back");
        int productNumber = scanner.nextInt();
        scanner.nextLine();
        if (productNumber == 0) {
            return;
        }
        cartService.removeFromCart(productNumber);
        System.out.println("Product have been remove from cart");
    }

    private void placeOrder() {
        if (cartService.viewCart().isEmpty()) {
            throw new EmptyCartException();
        }
        if (client == null) {
            client = readClientData();
        }
        cartService.placeOrder(nextOrderId.incrementAndGet(), client)
                .thenAccept(order -> System.out.println("Order "
                        + order.getId() + " has been processed" + "\n" + orderProcessor.generateInvoice(order)))
                .exceptionally(ex -> {
                    throw new IllegalArgumentException("Order failed");
                });
    }

    private Client readClientData() {
        System.out.println("Enter your name");
        String name = scanner.nextLine();
        System.out.println("Enter your last name");
        String lastName = scanner.nextLine();
        System.out.println("Enter your email");
        String email = scanner.nextLine();
        System.out.println("Enter your address");
        String address = scanner.nextLine();
        return new Client(name, lastName, email, address);
    }
}

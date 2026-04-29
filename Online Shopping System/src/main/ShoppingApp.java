package main;

import java.util.Scanner;
import dao.*;

public class ShoppingApp {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        ProductDAO productDAO = new ProductDAO();
        CartDAO cartDAO = new CartDAO();
        OrderDAO orderDAO = new OrderDAO();

        System.out.println("1.Register\n2.Login");
        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("Username: ");
            String u = sc.next();
            System.out.print("Password: ");
            String p = sc.next();
            userDAO.register(u, p);
        }

        System.out.print("Login Username: ");
        String user = sc.next();
        System.out.print("Password: ");
        String pass = sc.next();

        int userId = userDAO.login(user, pass);
        if (userId == -1) {
            System.out.println("Invalid login!");
            return;
        }

        while (true) {
            System.out.println("\n1.View Products\n2.Search\n3.Add to Cart\n4.View Cart\n5.Place Order\n6.Add Product\n7.Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    productDAO.viewProducts();
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    productDAO.searchProduct(name);
                    break;

                case 3:
                    System.out.print("Product ID: ");
                    int pid = sc.nextInt();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    cartDAO.addToCart(userId, pid, qty);
                    break;

                case 4:
                    cartDAO.viewCart(userId);
                    break;

                case 5:
                    orderDAO.placeOrder(userId);
                    break;

                case 6:
                    System.out.print("Name: ");
                    String n = sc.next();
                    System.out.print("Category: ");
                    String c = sc.next();
                    System.out.print("Price: ");
                    double pr = sc.nextDouble();
                    System.out.print("Stock: ");
                    int st = sc.nextInt();
                    productDAO.addProduct(n, c, pr, st);
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}

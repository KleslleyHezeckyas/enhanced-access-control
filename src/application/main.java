package application;

import java.util.Scanner;
import entities.User;
import entities.UserService;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        UserService service = new UserService();

        while (true) {
            System.out.println("\n1 - Register");
            System.out.println("2 - Login");
            System.out.println("3 - Exit");
            System.out.print("Select: ");
            String op = sc.nextLine();

            if (op.equals("1")) {
                 System.out.print("Username: ");
                 String username = sc.nextLine();

                if (service.usernameExists(username)){
                    System.out.println("Username already exists. ");
                    continue;
                }

                String password;
                while (true) {
                    System.out.print("Password: ");
                    password = sc.nextLine();

                    if (!service.validatePassword(password)) {
                        System.out.println("Password must contain: one uppercase letter, one number, and one special character.");
                        continue;

                    }
                    break;
                }

                boolean ok = service.register(username, password);
                if (ok) System.out.println("User registered successfully. ");
                else System.out.println("Registration failed. ");

            }else if (op.equals("2")){
                System.out.print("Username: ");
                String username = sc.nextLine();

                User u = service.getUser(username);
                if (u == null){
                    System.out.println("User not found. ");
                    continue;
                }

                if (u.isBlocked()) {
                    System.out.println("This account is blocked due to too many failed attempts");
                    continue;
                }

                int attempts = 0;
                boolean logged = false;

                while (attempts < 3) {
                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    if (u.isPasswordCorrect(pass)) {
                        System.out.println("Login successful!");
                        logged = true;
                        break;
                    }   else {
                        attempts++;
                        System.out.println("Incorrect password. Attempts left: " + (3 - attempts));
                    }
                }

                if (!logged) {
                    u.block();
                    System.out.println("Account blocked due to too many failed attempts.");
                }

            } else if (op.equals("3")) {
                break;
            }
        }

        sc.close();
    }
}

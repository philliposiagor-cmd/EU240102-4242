import java.util.Scanner;

public class LoginRegistrationSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String savedUsername = "";
        String savedPassword = "";

        int choice;

        do {
            System.out.println("\n=================================");
            System.out.println(" LOGIN & REGISTRATION SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine(); // Clears the buffer

            switch (choice) {

                case 1:

                    System.out.println("\n----- REGISTRATION -----");

                    System.out.print("Create Username: ");
                    savedUsername = input.nextLine();

                    System.out.print("Create Password: ");
                    savedPassword = input.nextLine();

                    System.out.println("Registration Successful!");
                    break;

                case 2:

                    if (savedUsername.equals("") || savedPassword.equals("")) {
                        System.out.println("Please register first.");
                        break;
                    }

                    int attempts = 3;
                    boolean loggedIn = false;

                    while (attempts > 0 && !loggedIn) {

                        System.out.println("\n----- LOGIN -----");

                        System.out.print("Username: ");
                        String username = input.nextLine();

                        System.out.print("Password: ");
                        String password = input.nextLine();

                        if (!username.equals(savedUsername) && !password.equals(savedPassword)) {
                            System.out.println("Wrong Username and Wrong Password.");
                        }
                        else if (!username.equals(savedUsername)) {
                            System.out.println("Wrong Username.");
                        }
                        else if (!password.equals(savedPassword)) {
                            System.out.println("Wrong Password.");
                        }
                        else {
                            System.out.println("\nLogin Successful!");
                            System.out.println("Welcome, " + username + "!");
                            loggedIn = true;
                            break;
                        }

                        attempts--;

                        if (attempts > 0) {
                            System.out.println("Attempts Remaining: " + attempts);
                        }
                        else {
                            System.out.println("Too many failed attempts.");
                        }
                    }

                    break;

                case 3:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 3);

        input.close();
    }
}
import java.util.Scanner;

public class LoginSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String savedUsername = "admin";
        String savedPassword = "1234";

        int attempts = 3;

        while (attempts > 0) {

            System.out.print("Enter Username: ");
            String username = input.nextLine();

            System.out.print("Enter Password: ");
            String password = input.nextLine();

            if (!username.equals(savedUsername) && !password.equals(savedPassword)) {
                System.out.println("Wrong Username and Wrong Password.");
            } else if (!username.equals(savedUsername)) {
                System.out.println("Wrong Username.");
            } else if (!password.equals(savedPassword)) {
                System.out.println("Wrong Password.");
            } else {
                System.out.println("Login Successful!");
                break;
            }

            attempts--;
            if (attempts > 0) {
                System.out.println("Please try again. Attempts left: " + attempts);
            } else {
                System.out.println("Too many failed attempts. Program closed.");
            }
        }

        input.close();
    }
}
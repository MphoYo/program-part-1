import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login login = new Login();

        System.out.println("Registration ");

        System.out.print("Enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter cell number (+27...): ");
        String cell = input.nextLine();

        // Register user
        String regMessage = login.registerUser(username, password, cell, firstName, lastName);
        System.out.println(regMessage);

        if (regMessage.equals("Registration successful.")) {
            System.out.println("\n=== Login ===");
            System.out.print("Enter username: ");
            String loginUser = input.nextLine();

            System.out.print("Enter password: ");
            String loginPass = input.nextLine();

            boolean success = login.loginUser(loginUser, loginPass);
            String message = login.returnLoginStatus(success);
            System.out.println(message);
        } else {
            System.out.println("Registration failed. Please try again.");
        }

        input.close();
    }
}



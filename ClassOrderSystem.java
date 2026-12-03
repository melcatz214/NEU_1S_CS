
import java.util.Scanner;

// MAIN CLASS
public class ClassOrderSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Login login = new Login();

        if (login.authenticate(input)) {
            System.out.println("\nWelcome to Class Order System!");
            System.out.println("Login successful!");
        } else {
            System.out.println("\nAccount temporarily locked.");
        }

        input.close();
    }
}

// LOGIN CLASS
class Login {

    // ENCAPSULATION
    private String username = "admin";
    private String password = "12345";

    // METHOD
    public boolean authenticate(Scanner input) {

        int attempts = 3;

        while (attempts > 0) {

            System.out.println("\n================================");
            System.out.println("       CLASS ORDER SYSTEM");
            System.out.println("================================");

            System.out.print("Enter Username: ");
            String user = input.nextLine();

            System.out.print("Enter Password: ");
            String pass = input.nextLine();

            if (user.equals(username) &&
                pass.equals(password)) {

                System.out.println("\nLogin Successful!");
                return true;

            } else {

                attempts--;

                System.out.println("\nInvalid username or password!");
                System.out.println("Attempts remaining: " + attempts);
            }
        }

        return false;
    }
}

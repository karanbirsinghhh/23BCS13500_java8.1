import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        // Hardcoded validation (demo purpose only)
        if ("admin".equals(username) && "1234".equals(password)) {
            System.out.println("Welcome, " + username + "! Login successful ✅");
        } else {
            System.out.println("Invalid username or password ❌");
        }

        sc.close();
    }
}

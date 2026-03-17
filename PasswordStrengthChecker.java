import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        checkStrength(password);
    }

    public static void checkStrength(String password) {

        int score = 0;

        // Length check
        if (password.length() >= 8) {
            score++;
        }

        // Uppercase check
        if (password.matches(".*[A-Z].*")) {
            score++;
        }

        // Lowercase check
        if (password.matches(".*[a-z].*")) {
            score++;
        }

        // Number check
        if (password.matches(".*[0-9].*")) {
            score++;
        }

        // Special character check
        if (password.matches(".*[!@#$%^&*()_+=<>?/{}~\\-].*")) {
            score++;
        }

        // Strength result
        System.out.println("\nPassword Strength:");

        if (score <= 2) {
            System.out.println("Weak ?");
        } else if (score == 3 || score == 4) {
            System.out.println("Medium ??");
        } else {
            System.out.println("Strong ?");
        }
    }
}
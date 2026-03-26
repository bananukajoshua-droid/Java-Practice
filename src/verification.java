import java.util.Scanner;

public class verification {
    public static void main(String []args) {
        Scanner scanner = new Scanner(System.in);
        String username;
        System.out.println("Enter your username: ");
        username = scanner.nextLine();
        if (username.length() < 4 || username.length() > 10) {
            System.out.println("Username must be between 4-10 charcters");
        } else if (username.contains(" ") ||username.contains("_")) {
            System.out.println("Username should not contain underscores or spaces ");
        } else {
            System.out.println("Welcome to the system");
        }
        scanner.close();

            }
        }


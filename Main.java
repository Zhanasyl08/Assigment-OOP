import entity.User;
import repository.UserRepository;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UserRepository userRepository = new UserRepository();

        System.out.println("===== eGov Console System =====");
        System.out.println("1. Registration");
        System.out.println("2. Exit");
        System.out.print("Choose option: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.print("Enter full name: ");
            String fullName = scanner.nextLine();
            System.out.print("Enter IIN (12 digits): ");
            String iin = scanner.nextLine();

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            User user = new User(fullName, iin, email, password);
            userRepository.save(user);
        } else {
            System.out.println("Goodbye!");
        }
    }
}

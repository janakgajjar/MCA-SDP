import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        InternetAccess internet = new ProxyInternet();
        Scanner scanner = new Scanner(System.in);

        System.out.println("   Company Internet Access    ");
        System.out.println("  ");
        System.out.println("1 google.com              ");
        System.out.println("2 facebook.com            ");
        System.out.println("3 github.com              ");
        System.out.println("4 gaming.com              ");
        System.out.println("5 instagram.com           ");
        System.out.println("6 adult.com               ");
        System.out.println("7 Exit                    ");

        while (true) 
        {
            System.out.print("Enter your choice (0-7): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid! Enter Only Numbers.\n");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            if (choice == 7) 
                {
                System.out.println("Goodbye!");
                break;
            }

            switch (choice) 
            {
                case 1: internet.connectTo("google.com");    break;
                case 2: internet.connectTo("facebook.com");  break;
                case 3: internet.connectTo("github.com");    break;
                case 4: internet.connectTo("gaming.com");    break;
                case 5: internet.connectTo("instagram.com"); break;
                case 6: internet.connectTo("adult.com");     break;
                default:
                    System.out.println("Invalid choice! ");
            }
            System.out.println();
        }
        scanner.close();
    }
}
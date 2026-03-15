import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        String type = "";

        System.out.println("--- Shape Creator ---");
        
        // Validation Loop: જ્યાં સુધી યુઝર 1, 2 કે 3 ન નાખે ત્યાં સુધી ચાલશે
        while (true) {
            System.out.println("\nSelect Shape Type:");
            System.out.println("1. Circle");
            System.out.println("2. Square");
            System.out.println("3. Oval");
            System.out.print("Enter your choice (1-3): ");
            
            if (sc.hasNextInt()) { // ચેક કરશે કે ઇનપુટ નંબર છે કે નહીં
                choice = sc.nextInt();
                if (choice >= 1 && choice <= 3) {
                    break; // સાચો ઇનપુટ મળે તો લૂપની બહાર નીકળો
                } else {
                    System.out.println("Error: Please enter a number between 1 and 3 only!");
                }
            } else {
                System.out.println("Error: Invalid input! Please enter a number.");
                sc.next(); // ખોટા ઇનપુટને ક્લિયર કરવા માટે
            }
        }

        // Choice મુજબ Type સેટ કરવો
        switch (choice) {
            case 1: type = "CIRCLE"; break;
            case 2: type = "SQUARE"; break;
            case 3: type = "OVAL"; break;
        }

        System.out.print("Enter Color: ");
        String color = sc.next();

        System.out.print("Is it filled? (true/false): ");
        while (!sc.hasNextBoolean()) { // Boolean validation
            System.out.println("Error: Please enter 'true' or 'false' only!");
            sc.next();
        }
        boolean filled = sc.nextBoolean();

        // Factory દ્વારા ઓબ્જેક્ટ મેળવવો
        Shape myShape = ShapeFactory.getShape(type, color, filled);

        if (myShape != null) {
            System.out.println("\n--- Result ---");
            System.out.println(myShape.draw());
            System.out.println(myShape.fillColor());
        }
        
        sc.close();
    }
}
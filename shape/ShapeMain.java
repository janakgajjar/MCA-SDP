import java.util.Scanner;

public class ShapeMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch=0;
        String type = "";

        System.out.println("-- Shape Creator --");
        while (true) 
        {
            System.out.println("\nSelect Shape Type:");
            System.out.println("1. Circle");
            System.out.println("2. Square");
            System.out.println("3. Oval");
            System.out.print("Enter your choice (1-3): ");
            
            if(sc.hasNextInt()) 
            {   
                ch=sc.nextInt();
                if(ch>=1 && ch<=3) 
                {
                    break; 
                } 
                else 
                {
                    System.out.println("Please enter a number between 1 and 3 only!");
                }
            } 
            else 
            {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
            }
        }
        switch(ch) 
        {
            case 1: 
                type="CIRCLE"; 
                break;
            case 2: 
                type="SQUARE"; 
                break;
            case 3: 
                type="OVAL"; 
                break;
        }

        System.out.print("Enter Color: ");
        String color = sc.next();

        System.out.print("Is it filled? (true/false): ");
        while(!sc.hasNextBoolean()) 
        {
            System.out.println("Error: Please enter 'true' or 'false' only!");
            sc.next();
        }
        boolean filled = sc.nextBoolean();

        Shape myShape = Shapedemo.getShape(type, color, filled);

        if(myShape != null) 
        {
            System.out.println("\n--- Result ---");
            System.out.println(myShape.draw());
            System.out.println(myShape.fillcolor());
        }
        
        sc.close();
    }
}
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("   GUI System - Abstract Factory Pattern   ");
        System.out.println("\nChoose your platform:");
        System.out.println("1. Windows");
        System.out.println("2. Mac");
        System.out.print("Enter your choice (1 or 2): ");
        
        int ch = sc.nextInt();
        
        GUIFactory factory;
      
        if(ch == 1) 
        {
            factory = new WindowsFactory();
            System.out.println("\n*** Windows UI Selected ***");
        } 
        else if(ch == 2) 
        {
            factory = new MacFactory();
            System.out.println("\n*** Mac UI Selected ***");
        } 
        else 
        {
            System.out.println("Invalid choice! Defaulting to Windows.");
            factory = new WindowsFactory();
        }
        
        System.out.println("\nChoose component type:");
        System.out.println("1. Button");
        System.out.println("2. Checkbox");
        System.out.print("Enter your choice (1 or 2): ");
        
        int componentChoice = sc.nextInt();
        
        System.out.println("\n=============");
        
        if(componentChoice == 1) 
        {
            Button button = factory.createButton();
            System.out.println("Action: " + button.click());
        } 
        else if(componentChoice == 2) 
        {
            Checkbox checkbox = factory.createCheckbox();
            System.out.println("Action: " + checkbox.check());
        } 
        else 
        {
            System.out.println("Invalid component choice!");
        }
        sc.close();
    }
}
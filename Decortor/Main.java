import java.util.Scanner;

public class Main {
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("  DATASOURCE DECORATOR PATTERN ");

        System.out.print("Enter a message to process: ");
        String message = "";
        if (scanner.hasNextLine()) 
        {
            message = scanner.nextLine();
        }

        try 
        {            
            DataSource pipeline = new Logging(new Compression(new Encryption(new FileDataSource("output.txt"))));

            System.out.println("\n--- WRITING DATA ---");
            pipeline.writeData(message);

            System.out.println("\n--- READING DATA ---");
            String result = pipeline.readData();

            System.out.println("\n============================================================");
            System.out.println("Final Decoded Result : \"" + result + "\"");
            System.out.println("Original Matched?    : " + message.equals(result));
            System.out.println("============================================================");

        }catch (Exception e) {
            System.out.println("\n[ERROR] An error occurred during processing: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

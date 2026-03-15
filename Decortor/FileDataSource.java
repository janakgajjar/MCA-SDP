import java.io.*;

public class FileDataSource implements DataSource 
{
    private String filename;

    public FileDataSource(String filename) 
    {
        this.filename = filename;
    }

    @Override
    public void writeData(String data) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(data);
            System.out.println("Writing data to '" + filename + "': " + data);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    @Override
    public String readData() {
        StringBuilder content = new StringBuilder();
 
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            System.out.println("Read data from '" + filename + "': " + content.toString());
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
            return "";
        }
        return content.toString();
    }
}
import java.lang.reflect.Constructor;

class DatabaseConnectionManager implements Cloneable 
{

    // 'volatile' keyword threads vache data visibility ensure kare che.
    private static volatile DatabaseConnectionManager instance = null;

    
    private DatabaseConnectionManager() 
    {
       
        if (instance != null) 
        {
            throw new RuntimeException("Use getInstance() method to get the object.");
        }
        System.out.println("--- Database Connection Established ---");
    }

    public static DatabaseConnectionManager getInstance() 
    {
        if (instance == null) 
        { 
            synchronized (DatabaseConnectionManager.class) 
            { 
                if (instance == null) 
                { 
                    instance = new DatabaseConnectionManager();
                }
            }
        }
        return instance;
    }

    // Clone Prevention: Duplicate object banata rokva mate.
    @Override
    protected Object clone() throws CloneNotSupportedException 
    {
        throw new CloneNotSupportedException("Cloning of this class is not allowed!");
    }

    public void displayMessage()
    {
        System.out.println("Working with Database using instance: " + this.hashCode());
    }
}

public class DatabaseConnectionManager
{
    public static void main(String[] args) 
    {
        Thread t1 = new Thread(() ->
        {
            DatabaseConnectionManager db1 = DatabaseConnectionManager.getInstance();
            db1.displayMessage();
        });

        
        Thread t2 = new Thread(() -> 
        {
            DatabaseConnectionManager db2 = DatabaseConnectionManager.getInstance();
            db2.displayMessage();
        });

        t1.start();
        t2.start();
    }
}
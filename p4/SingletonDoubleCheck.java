class DatabaseConnection {
    private static volatile DatabaseConnection instance;

    private DatabaseConnection() {
        System.out.println("--- [System] New Database Connection Created ---");
    }

    public static DatabaseConnection getInstance() {
        // First check (without locking)
        if (instance == null) {
            // Locking only during first-time creation
            synchronized (DatabaseConnection.class) {
                // Second check (inside lock)
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    public void showMessage(String threadName) {
        System.out.println(threadName + " is using Instance Hashcode: " + this.hashCode());
    }
}

public class SingletonDoubleCheck {
    public static void main(String[] args) {
        
        System.out.println("=== Double-Checked Locking Program Started ===\n");

        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                DatabaseConnection db1 = DatabaseConnection.getInstance();
                db1.showMessage("Thread-1");
            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                DatabaseConnection db2 = DatabaseConnection.getInstance();
                db2.showMessage("Thread-2");
            }
        });

        t1.start();
        t2.start();
    }
}
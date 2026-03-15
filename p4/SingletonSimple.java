// Singleton Class with Double-Checked Locking
class DatabaseConnection {
    // 1. volatile keyword: આ સુનિશ્ચિત કરે છે કે instance માં થતા ફેરફારો બધા થ્રેડ્સને તરત જ દેખાય.
    private static volatile DatabaseConnection instance;

    // 2. Private Constructor: ક્લાસની બહારથી નવો ઓબ્જેક્ટ બનાવતા રોકે છે.
    private DatabaseConnection() {
        System.out.println("--- [System] New Database Connection Created ---");
    }

    // 3. Static Method: જે ઓબ્જેક્ટ રિટર્ન કરે છે
    public static DatabaseConnection getInstance() {
        // પહેલું ચેક (Lock વગર): જો ઓબ્જેક્ટ પહેલેથી હોય તો લોકિંગની જરૂર નથી.
        if (instance == null) {
            // માત્ર ત્યારે જ લોક કરો જ્યારે ઓબ્જેક્ટ પહેલીવાર બનાવવાનો હોય.
            synchronized (DatabaseConnection.class) {
                // બીજું ચેક (Lock ની અંદર): ખાતરી કરો કે બીજા કોઈ થ્રેડે હમણાં જ ઓબ્જેક્ટ નથી બનાવ્યો ને?.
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

// Main Class
public class SingletonDoubleCheck {
    public static void main(String[] args) {
        
        System.out.println("=== Double-Checked Locking Program Started ===\n");

        // Thread 1: ડેટાબેઝ ઓબ્જેક્ટ મેળવવાનો પ્રયત્ન કરે છે
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                DatabaseConnection db1 = DatabaseConnection.getInstance();
                db1.showMessage("Thread-1");
            }
        });

        // Thread 2: તે જ સમયે ઓબ્જેક્ટ મેળવવાનો પ્રયત્ન કરે છે
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                DatabaseConnection db2 = DatabaseConnection.getInstance();
                db2.showMessage("Thread-2");
            }
        });

        // બંને થ્રેડ્સ શરૂ કરો
        t1.start();
        t2.start();
    }
}
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logging extends DatasourceDec {

    private String loglevel;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Logging(DataSource wrapper) {
        super(wrapper);
        this.loglevel = "INFO";
    }

    private void setLevel(String data) 
    {
        int size = data.length();
        if (size == 0) {
            loglevel = "ERROR";
        } else if (size > 20) {
            loglevel = "WARN";
        } else {
            loglevel = "INFO";
        }
    }

    private void log(String action, String data) 
    {
        setLevel(data);
        String time = LocalDateTime.now().format(FMT);
        System.out.println(time + " " + action
                + " size=" + data.length() + " [" + loglevel + "]");
    }

    @Override
    public void writeData(String data) 
    {
        log("WRITE_START", data);
        wrapper.writeData(data);
        log("WRITE_DONE ", data);
    }

    @Override
    public String readData() {
        log("READ_START", "");
        String result = wrapper.readData();
        log("READ_DONE ", result);
        return result;
    }
}

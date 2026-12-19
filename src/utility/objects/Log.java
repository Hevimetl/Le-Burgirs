package utility.objects;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Log {
    private String timestamp;
    private String user;
    private String transaction;
    private String data;


    public Log(String user, String transaction, String data) {
        this.timestamp = getCurrentTimestamp();
        this.user = user;
        this.transaction = transaction;
        this.data = data;
    }


    private String getCurrentTimestamp() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(new Date());
    }


    public String getTimestamp() { return timestamp; }
    public String getUser() { return user; }
    public String getTransaction() { return transaction; }
    public String getData() { return data; }

    @Override
    public String toString() {
        return timestamp + " | User: " + user + " | Action: " + transaction + " | Data: " + data;
    }
}

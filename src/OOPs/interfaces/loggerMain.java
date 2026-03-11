package OOPs.interfaces;



interface Formatter {
    String format(String message);
}

class PlainFormatter implements Formatter {
    public String format(String message) {
        // Return the message as-is
        return message;
    }
}

class JsonFormatter implements Formatter {
    public String format(String message) {
        // Return the message wrapped in JSON
        return "{\"log\": \"" + message + "\"}";
    }
}

class Logger {
    private Formatter formatter;

    public Logger(Formatter formatter) {
        this.formatter = formatter;
    }

    public void log(String message) {
        // Use formatter and print result
        String formattedMessage = formatter.format(message);
        System.out.println(formattedMessage);
    }
}

// Test
public class loggerMain {
    public static void main(String[] args) {

        Logger plainLogger = new Logger(new PlainFormatter());
        plainLogger.log("Server started on port 8080");

        Logger jsonLogger = new Logger(new JsonFormatter());
        jsonLogger.log("Server started on port 8080");
    }
}

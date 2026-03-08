package kvstore.util;

import java.time.LocalDateTime;

public class Logger {

    public static void info(String msg) {
        System.out.println("[INFO] " + LocalDateTime.now() + " - " + msg);
    }

    public static void error(String msg) {
        System.err.println("[ERROR] " + LocalDateTime.now() + " - " + msg);
    }
}
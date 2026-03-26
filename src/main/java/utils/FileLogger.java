package utils;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class FileLogger {
    private static final String FILE = "mail_log.txt";

    public static synchronized void log(String msg) {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write("[" + LocalDateTime.now() + "] " + msg + "\n");
        } catch (IOException e) {
            System.out.println("Không ghi được log file");
        }
    }
}
package Prac5;

import java.io.*;
import java.time.LocalDateTime;

enum LogLevel { INFO, WARNING, ERROR }

public class Logger {
    private static volatile Logger instance; // Потокобезопасность үшін volatile [cite: 95]
    private LogLevel currentLogLevel = LogLevel.INFO;
    private String logFilePath = "app.log";

    private Logger() {
        loadConfiguration();
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    private void loadConfiguration() {
        try {
            this.currentLogLevel = LogLevel.INFO;
        } catch (Exception e) {
            System.out.println("Config load error: " + e.getMessage());
        }
    }

    public void setLogLevel(LogLevel level) { this.currentLogLevel = level; } // [cite: 103]

    public synchronized void log(String message, LogLevel level) {
        if (level.ordinal() >= currentLogLevel.ordinal()) { // Деңгей бойынша сүзу [cite: 102]
            String logEntry = String.format("[%s] [%s]: %s", LocalDateTime.now(), level, message);
            try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {
                out.println(logEntry);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
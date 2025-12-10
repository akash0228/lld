package com.akash.lld.logger;

public class Logger {
    private static volatile Logger instance = null;

    private Logger(){
        System.out.println("Logger Initialized.");
    }

    public static Logger getInstance(){
        if (instance == null){
            synchronized (Logger.class){
                if (instance == null){
                    instance = new Logger();
                }
            }
        }

        return instance;
    }

    public void log(String message){
        System.out.println("[Log]"+message);
    }
}

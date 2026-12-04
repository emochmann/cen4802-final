package org.example;

import java.util.logging.Logger;

public class AppLogger {

    // Return a logger for the specified application class
    public static Logger getLogger(Class<?> clazz) {
        return Logger.getLogger(clazz.getName());
    }
}
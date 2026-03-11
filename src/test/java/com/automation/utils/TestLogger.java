package com.automation.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestLogger {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void info(String message) {
        System.out.println("[INFO] " + getCurrentTime() + " - " + message);
    }

    public static void error(String message) {
        System.err.println("[ERROR] " + getCurrentTime() + " - " + message);
    }

    public static void warning(String message) {
        System.out.println("[WARNING] " + getCurrentTime() + " - " + message);
    }

    public static void success(String message) {
        System.out.println("[SUCCESS] " + getCurrentTime() + " - " + message);
    }

    public static void debug(String message) {
        System.out.println("[DEBUG] " + getCurrentTime() + " - " + message);
    }

    private static String getCurrentTime() {
        return LocalDateTime.now().format(formatter);
    }

    private static String repeatString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void printTestSeparator(String testName) {
        System.out.println("\n" + repeatString("=", 60));
        System.out.println("TEST: " + testName);
        System.out.println(repeatString("=", 60) + "\n");
    }

    public static void printResultsHeader() {
        System.out.println("\n" + repeatString("=", 60));
        System.out.println("TEST RESULTS");
        System.out.println(repeatString("=", 60) + "\n");
    }
}

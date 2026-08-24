package com.example;

/**
 * A tiny utility class that exists purely so the Maven "compile" and
 * "test" pipeline stages have real Java code to build and verify.
 */
public class AppInfo {

    public String getAppName() {
        return "Travel Website";
    }

    public int add(int a, int b) {
        return a + b;
    }
}

package com.tech.tech201;

public class JDKVersionCheck {
    public static void main(String[] args) {
        String version = System.getProperty("java.version");
        System.out.println("JDK Version: " + version);

        int majorVersion;
        if (version.startsWith("1.")) {
            majorVersion = Integer.parseInt(version.split("\\.")[1]);
        } else {
            majorVersion = Integer.parseInt(version.split("\\.")[0]);
        }

        if (majorVersion < 11) {
            System.out.println("Warning: You are using an older version of Java. It's recommended to upgrade to Java 11 or higher.");
        } else {
            System.out.println("You are using a compatible version of Java.");
        }
    }
}
package com.tech;

import java.io.File;

public class PackageCreator {
    public static void main(String[] args) {
        // Adjust this path to match your project structure
        String basePath = "src/com/tech";

        // Range of packages to create
        int start = 204;
        int end = 215;

        for (int i = start; i <= end; i++) {
            String packageName = "tech" + i;
            File dir = new File(basePath, packageName);

            if (!dir.exists()) {
                boolean created = dir.mkdirs();
                if (created) {
                    System.out.println("✅ Created package: com.tech." + packageName);
                } else {
                    System.out.println("❌ Failed to create: com.tech." + packageName);
                }
            } else {
                System.out.println("⚠️ Already exists: com.tech." + packageName);
            }
        }
    }
}

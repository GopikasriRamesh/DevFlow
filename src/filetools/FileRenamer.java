package filetools;

import java.io.File;
import utils.InputHelper;

public class FileRenamer {

    public static void execute() {
        System.out.println("\n--- 📂 BULK FILE RENAMER ---");
        
        // 1. Get and validate target directory path
        String dirPath = InputHelper.readString("Enter the absolute directory path: ");
        File directory = new File(dirPath);

        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("❌ Error: Provided path does not exist or is not a valid directory.");
            return;
        }

        // 2. Get formatting preferences from user
        String prefix = InputHelper.readString("Enter the new prefix name (e.g., portfolio_): ");
        String extensionFilter = InputHelper.readString("Filter by extension? (e.g., .png or press Enter for all): ").toLowerCase();

        // 3. Fetch list of files
        File[] files = directory.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("⚠️ No files found in the specified directory.");
            return;
        }

        System.out.println("\nProcessing items...");
        int renameCount = 0;

        // 4. Execution loop
        for (File file : files) {
            // Skip subdirectories; we only want to rename target files
            if (file.isFile()) {
                String fileName = file.getName();

                // Apply extension filter if provided
                if (!extensionFilter.isEmpty() && !fileName.toLowerCase().endsWith(extensionFilter)) {
                    continue;
                }

                // Extract the current file extension to preserve it
                String currentExtension = "";
                int dotIndex = fileName.lastIndexOf('.');
                if (dotIndex > 0) {
                    currentExtension = fileName.substring(dotIndex); // e.g., ".png"
                }

                // Construct the brand new file path structure
                renameCount++;
                String newFileName = prefix + renameCount + currentExtension;
                File destinationFile = new File(directory, newFileName);

                // Execute physical rename transaction on system disk
                if (file.renameTo(destinationFile)) {
                    System.out.println("   ✓ Renamed: " + fileName + " ➔ " + newFileName);
                } else {
                    System.out.println("   ❌ Failed to rename: " + fileName);
                    renameCount--; // Rollback counter trace if transaction physically fails
                }
            }
        }

        System.out.println("\n✨ Completed! Successfully renamed " + renameCount + " files.");
    }
}
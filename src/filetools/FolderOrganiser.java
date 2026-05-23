package filetools;

import java.io.File;
import java.util.HashMap;
import utils.InputHelper;

public class FolderOrganiser {

    // A static map to define our extension rules
    private static final HashMap<String, String> EXTENSION_MAP = new HashMap<>();

    static {
        // Images
        EXTENSION_MAP.put("jpg", "Images");
        EXTENSION_MAP.put("jpeg", "Images");
        EXTENSION_MAP.put("png", "Images");
        EXTENSION_MAP.put("gif", "Images");
        
        // Documents
        EXTENSION_MAP.put("pdf", "Documents");
        EXTENSION_MAP.put("docx", "Documents");
        EXTENSION_MAP.put("txt", "Documents");
        EXTENSION_MAP.put("xlsx", "Documents");
        
        // Audio/Video
        EXTENSION_MAP.put("mp3", "Media");
        EXTENSION_MAP.put("mp4", "Media");
        EXTENSION_MAP.put("mkv", "Media");
        
        // Code/Archives
        EXTENSION_MAP.put("zip", "Archives");
        EXTENSION_MAP.put("rar", "Archives");
        EXTENSION_MAP.put("json", "Code_Data");
        EXTENSION_MAP.put("java", "Code_Data");
    }

    public static void execute() {
        System.out.println("\n--- 🗂️ SMART FOLDER ORGANIZER ---");
        
        String dirPath = InputHelper.readString("Enter the absolute directory path to clean up: ");
        File targetDirectory = new File(dirPath);

        // Validation
        if (!targetDirectory.exists() || !targetDirectory.isDirectory()) {
            System.out.println("❌ Error: Provided path does not exist or is not a valid directory.");
            return;
        }

        File[] files = targetDirectory.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("⚠️ No files found to organize.");
            return;
        }

        int movedCount = 0;
        System.out.println("\nSorting files into designated folders...");

        for (File file : files) {
            // We only want to move actual files, skip folders already inside
            if (file.isFile()) {
                String fileName = file.getName();
                int dotIndex = fileName.lastIndexOf('.');

                if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
                    String extension = fileName.substring(dotIndex + 1).toLowerCase();
                    
                    // Determine the target subfolder name based on our map
                    // If it's an unmapped extension (like .xyz), we bundle it into "Others"
                    String targetFolderName = EXTENSION_MAP.getOrDefault(extension, "Others");

                    // Create the full path for the new folder directory
                    File destinationFolder = new File(targetDirectory, targetFolderName);
                    
                    // Physical execution check: if folder doesn't exist on disk, build it safely
                    if (!destinationFolder.exists()) {
                        destinationFolder.mkdirs();
                    }

                    // Define the target destination path including the original filename
                    File destinationFile = new File(destinationFolder, fileName);

                    // Move the file natively across directories
                    if (file.renameTo(destinationFile)) {
                        System.out.println("   ➔ Moved: " + fileName + " to " + targetFolderName + "/");
                        movedCount++;
                    } else {
                        System.out.println("   ❌ Failed to move: " + fileName);
                    }
                }
            }
        }

        System.out.println("\n✨ Cleanup finished! Successfully categorized " + movedCount + " files.");
    }
}
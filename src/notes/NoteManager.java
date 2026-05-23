package notes;

import java.io.*;
import java.util.ArrayList;
import utils.InputHelper;

public class NoteManager {

    // Relative path to save our plain text file data database
    private static final String FILE_PATH = "data/notes.txt";

    public static void execute() {
        boolean inNotesMenu = true;

        while (inNotesMenu) {
            System.out.println("\n--- 📝 NOTES & SNIPPET SAVER ---");
            System.out.println("1. Save New Note/Snippet");
            System.out.println("2. View All Notes");
            System.out.println("3. Search Notes by Keyword");
            System.out.println("4. Back to Main Menu");

            int choice = InputHelper.readInt("\nSelect an option (1-4): ");
            switch (choice) {
                case 1:
                    saveNote();
                    break;
                case 2:
                    viewAllNotes();
                    break;
                case 3:
                    searchNotes();
                    break;
                case 4:
                    inNotesMenu = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please pick between 1 and 4.");
            }
        }
    }

    // 1. SAVE NOTE: Uses BufferedWriter to append plain text to disk safely
    private static void saveNote() {
        System.out.println("\n--- 📥 SAVE NEW NOTE ---");
        String title = InputHelper.readString("Enter note title/tag: ");
        String content = InputHelper.readString("Enter content / code snippet: ");

        // Ensure the data directory exists before trying to create the file
        File file = new File(FILE_PATH);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        // Try-with-resources automatically closes file streams when finished
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            // Format: Title | Content
            writer.write(title + " | " + content);
            writer.newLine();
            System.out.println("✨ Success! Note saved locally to " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("❌ Critical File Error: Could not save note to disk: " + e.getMessage());
        }
    }

    // 2. VIEW ALL NOTES: Uses BufferedReader to extract and parse text blocks
    private static void viewAllNotes() {
        System.out.println("\n--- 📋 ALL SAVED NOTES ---");
        File file = new File(FILE_PATH);

        if (!file.exists() || file.length() == 0) {
            System.out.println("⚠️ No notes found. Try adding some first!");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            int counter = 1;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" \\| ", 2);
                if (parts.length == 2) {
                    System.out.printf("%d. [%s]\n   ➔ %s\n", counter++, parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("❌ Error parsing saved notes data: " + e.getMessage());
        }
    }

    // 3. SEARCH NOTES: Filters through our array collections using string tokens
    private static void searchNotes() {
        System.out.println("\n--- 🔍 SEARCH SNIPPETS ---");
        File file = new File(FILE_PATH);

        if (!file.exists() || file.length() == 0) {
            System.out.println("⚠️ No data available to search.");
            return;
        }

        String keyword = InputHelper.readString("Enter search keyword: ").toLowerCase();
        boolean foundMatches = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            int counter = 1;
            while ((line = reader.readLine()) != null) {
                if (line.toLowerCase().contains(keyword)) {
                    String[] parts = line.split(" \\| ", 2);
                    if (parts.length == 2) {
                        System.out.printf("🎯 Match Found -> #%d. [%s]\n   ➔ %s\n", counter++, parts[0], parts[1]);
                        foundMatches = true;
                    }
                }
            }
            if (!foundMatches) {
                System.out.println("🔍 No notes matched the keyword: \"" + keyword + "\"");
            }
        } catch (IOException e) {
            System.out.println("❌ Error scanning notes data stream: " + e.getMessage());
        }
    }
}
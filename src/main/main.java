package main;

import filetools.FileRenamer;
import filetools.FolderOrganiser;
import notes.NoteManager;
import productivity.PomodoroTimer;
import security.PasswordGenerator;
import utils.InputHelper;

public class main {
    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("    🚀 WELCOME TO DEVFLOW TOOLKIT 🚀     ");
        System.out.println("=========================================");

        while (running) {
            displayMainMenu();
            int choice = InputHelper.readInt("\nSelect an option (1-6): ");

            switch (choice) {
                case 1:
                    System.out.println("\n📂 Opening [Bulk File Renamer]...");
                    FileRenamer.execute();
                    break;
                case 2:
                    System.out.println("\n🗂️ Opening [Smart Folder Organizer]...");
                    FolderOrganiser.execute();
                    break;
                case 3:
                    System.out.println("\n🔑 Opening [Password Generator]...");
                    PasswordGenerator.execute();
                    break;
                case 4:
                    System.out.println("\n⏱️ Opening [Pomodoro Timer]...");
                    PomodoroTimer.execute();
                    break;
                case 5:
                    System.out.println("\n📝 Opening [Notes/Snippet Saver]...");
                    NoteManager.execute();
                    break;
                case 6:
                    System.out.println("\n👋 Exiting DevFlow. Keep crushing your goals!");
                    running = false;
                    break;
                default:
                    System.out.println("❌ Choice out of range. Please choose between 1 and 6.");
            }
            
            if (running) {
                InputHelper.readString("\nPress Enter to return to main menu...");
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Bulk File Renamer");
        System.out.println("2. Smart Folder Organizer");
        System.out.println("3. Password Generator");
        System.out.println("4. Pomodoro Timer");
        System.out.println("5. Notes/Snippet Saver");
        System.out.println("6. Exit");
    }
}
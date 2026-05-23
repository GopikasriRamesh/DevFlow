package productivity;

import java.awt.Toolkit; // Import for the system beep sound
import utils.InputHelper;

public class PomodoroTimer {

    private static volatile boolean timerRunning = false;
    private static int sessionCount = 0;

    public static void execute() {
        System.out.println("\n--- ⏱️ POMODORO TIMER ---");
        System.out.println("Standard: 25 mins focus followed by a 5 min break.");
        
        int focusMins = InputHelper.readInt("Enter focus duration in minutes (Default 25): ");
        if (focusMins <= 0) focusMins = 25;

        int breakMins = InputHelper.readInt("Enter break duration in minutes (Default 5): ");
        if (breakMins <= 0) breakMins = 5;

        System.out.println("\n🚀 Pomodoro started! Press ENTER at any time to stop the timer.");
        timerRunning = true;
        sessionCount++;

        final int finalFocusMins = focusMins;
        final int finalBreakMins = breakMins;

        Thread timerThread = new Thread(() -> {
            try {
                // 1. FOCUS SESSION
                runCountdown("🔴 [Focus Session #" + sessionCount + "]", finalFocusMins);
                
                if (timerRunning) {
                    // Alert the user physically and visually!
                    triggerAlertSound(3); // Beep 3 times
                    System.out.println("\n\n=========================================");
                    System.out.println("   🔔 FOCUS TIME UP! STEP AWAY FROM CODE 🔔");
                    System.out.println("=========================================");
                    
                    // 2. BREAK SESSION
                    runCountdown("🟢 [Break Time]", finalBreakMins);
                }
                
                if (timerRunning) {
                    // Alert that break is over
                    triggerAlertSound(2); // Beep 2 times
                    System.out.println("\n\n=========================================");
                    System.out.println("   💪 BREAK OVER! TIME TO CRUSH IT AGAIN 💪");
                    System.out.println("=========================================");
                    timerRunning = false;
                }
            } catch (InterruptedException e) {
                System.out.println("\n⏹️ Timer was stopped early.");
            }
        });

        timerThread.start();
        InputHelper.readString(""); 

        if (timerRunning) {
            timerRunning = false;
            timerThread.interrupt(); 
        }
    }

    private static void runCountdown(String label, int totalMinutes) throws InterruptedException {
        int totalSeconds = totalMinutes * 60;

        for (int i = totalSeconds; i > 0; i--) {
            if (!timerRunning) break;

            int minsLeft = i / 60;
            int secsLeft = i % 60;

            System.out.printf("\r%s Remaining: %02d:%02d", label, minsLeft, secsLeft);
            Thread.sleep(1000); 
        }
    }

    // Helper method to sound the system alert multiple times
    private static void triggerAlertSound(int count) {
        for (int i = 0; i < count; i++) {
            try {
                Toolkit.getDefaultToolkit().beep();
                Thread.sleep(400); // Tiny pause between beeps so they don't blend together
            } catch (InterruptedException e) {
                // Handle silently if interrupted
            }
        }
    }
}
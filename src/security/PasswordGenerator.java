package security;

import java.security.SecureRandom;
import utils.InputHelper;

public class PasswordGenerator {

    // Character pools for password generation
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[{]};:',<.>/?";

    public static void execute() {
        System.out.println("\n--- 🔑 SECURE PASSWORD GENERATOR ---");

        // 1. Gather configuration preferences from user
        int length = InputHelper.readInt("Enter desired password length (minimum 6): ");
        if (length < 6) {
            System.out.println("⚠️ Length too short for safety. Defaulting to 12 characters.");
            length = 12;
        }

        String includeUpper = InputHelper.readString("Include uppercase letters? (y/n): ").toLowerCase();
        String includeNumbers = InputHelper.readString("Include numbers? (y/n): ").toLowerCase();
        String includeSymbols = InputHelper.readString("Include special characters/symbols? (y/n): ").toLowerCase();

        // 2. Build our dynamic character pool based on configurations
        StringBuilder charPool = new StringBuilder(LOWERCASE);
        StringBuilder guaranteedChars = new StringBuilder();
        SecureRandom random = new SecureRandom();

        // Always include at least one lowercase letter to guarantee diversity
        guaranteedChars.append(LOWERCASE.charAt(random.nextInt(LOWERCASE.length())));

        if (includeUpper.equals("y") || includeUpper.equals("yes")) {
            charPool.append(UPPERCASE);
            guaranteedChars.append(UPPERCASE.charAt(random.nextInt(UPPERCASE.length())));
        }
        if (includeNumbers.equals("y") || includeNumbers.equals("yes")) {
            charPool.append(NUMBERS);
            guaranteedChars.append(NUMBERS.charAt(random.nextInt(NUMBERS.length())));
        }
        if (includeSymbols.equals("y") || includeSymbols.equals("yes")) {
            charPool.append(SYMBOLS);
            guaranteedChars.append(SYMBOLS.charAt(random.nextInt(SYMBOLS.length())));
        }

        // 3. Generate the core password string
        StringBuilder password = new StringBuilder();
        
        // First, add the guaranteed characters to meet complexity rules
        password.append(guaranteedChars);

        // Fill up the rest of the requested length from the entire allowed pool
        String pool = charPool.toString();
        for (int i = password.length(); i < length; i++) {
            int randomIndex = random.nextInt(pool.length());
            password.append(pool.charAt(randomIndex));
        }

        // 4. Shuffle the characters so the guaranteed prefixes aren't predictable
        String finalPassword = shuffleString(password.toString(), random);

        // 5. Output the result
        System.out.println("\n=========================================");
        System.out.println("🔑 Generated Password: " + finalPassword);
        System.out.println("=========================================");
    }

    // Modern Fisher-Yates shuffle algorithm implemented on a character array
    private static String shuffleString(String input, SecureRandom random) {
        char[] characters = input.toCharArray();
        for (int i = characters.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = characters[i];
            characters[i] = characters[j];
            characters[j] = temp;
        }
        return new String(characters);
    }
}
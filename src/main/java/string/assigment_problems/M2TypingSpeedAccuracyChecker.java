package string.assigment_problems;

public class M2TypingSpeedAccuracyChecker {
    public static void checkTypingAccuracy(String original, String typed) {
        if (original.length() != typed.length()) {
            System.out.println("Original and typed text must have equal length");
            return;
        }

        int matchedCharacters = 0;
        int firstMismatch = -1;
        for (int index = 0; index < original.length(); index++) {
            if (original.charAt(index) == typed.charAt(index)) {
                matchedCharacters++;
            } else if (firstMismatch == -1) {
                firstMismatch = index;
            }
        }

        double accuracy = matchedCharacters * 100.0 / original.length();
        if (original.isEmpty()) {
            accuracy = 100.0;
        }

        if (firstMismatch == -1) {
            System.out.printf("Matched: %d/%d | Accuracy: %.2f%% | No Mismatches%n",
                    matchedCharacters, original.length(), accuracy);
        } else {
            System.out.printf("Matched: %d/%d | Accuracy: %.2f%% | First Mismatch at position %d ('%c' vs '%c')%n",
                    matchedCharacters, original.length(), accuracy, firstMismatch + 1,
                    original.charAt(firstMismatch), typed.charAt(firstMismatch));
        }
    }

    public static void main(String[] args) {
        checkTypingAccuracy("hello world", "hello worlt");
    }
}

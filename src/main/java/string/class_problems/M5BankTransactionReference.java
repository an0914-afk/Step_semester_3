package string.class_problems;

public class M5BankTransactionReference {
    public static String normalizeReference(String raw) {
        String reference = raw.trim();
        if (reference.length() < 3) {
            return reference.toUpperCase();
        }

        String bankCode = reference.substring(0, 3).toUpperCase();
        return bankCode + reference.substring(3);
    }

    public static String validateAndFormat(String reference) {
        if (reference.length() != 14) {
            return "Invalid: wrong length";
        }

        for (int index = 0; index < 3; index++) {
            if (!Character.isLetter(reference.charAt(index))) {
                return "Invalid: bank code must be 3 letters";
            }
        }

        for (int index = 3; index < reference.length(); index++) {
            if (!Character.isDigit(reference.charAt(index))) {
                return "Invalid: body must contain only digits";
            }
        }

        StringBuilder formatted = new StringBuilder();
        formatted.append('[').append(reference, 0, 3).append("] DATE: ");
        formatted.append(reference, 3, 5).append('/');
        formatted.append(reference, 5, 7).append('/');
        formatted.append(reference, 7, 9).append(" | SEQ: ");
        formatted.append(reference, 9, 14);
        return formatted.toString();
    }

    public static void main(String[] args) {
        String normalized = normalizeReference(" hdf03022600042 ");
        System.out.println(validateAndFormat(normalized));

        normalized = normalizeReference("12F03022600042");
        System.out.println(validateAndFormat(normalized));
    }
}

package string.assigment_problems;

public class M4LibraryIsbnNormalizer {
    public static String normalizeCode(String raw) {
        String code = raw.trim();
        if (code.length() < 3) {
            return code.toUpperCase();
        }
        return code.substring(0, 3).toUpperCase() + code.substring(3);
    }

    public static String validateAndFormat(String code) {
        if (code.length() != 13) {
            return "Invalid: wrong length";
        }

        for (int index = 0; index < 3; index++) {
            if (!Character.isLetter(code.charAt(index))) {
                return "Invalid: publisher code must be 3 letters";
            }
        }

        for (int index = 3; index < code.length(); index++) {
            if (!Character.isDigit(code.charAt(index))) {
                return "Invalid: body must contain only digits";
            }
        }

        StringBuilder formatted = new StringBuilder();
        formatted.append('[').append(code, 0, 3).append("] YEAR: ");
        formatted.append(code, 3, 7).append(" | CATALOG: ");
        formatted.append(code, 7, 13);
        return formatted.toString();
    }

    public static void main(String[] args) {
        String normalized = normalizeCode(" pen2026004251 ");
        System.out.println(validateAndFormat(normalized));

        normalized = normalizeCode("12N2026004251");
        System.out.println(validateAndFormat(normalized));
    }
}

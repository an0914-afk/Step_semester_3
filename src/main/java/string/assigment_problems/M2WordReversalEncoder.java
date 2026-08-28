package string.assigment_problems;

public class M2WordReversalEncoder {
    public static String reverseEachWord(String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        for (int index = 0; index < words.length; index++) {
            StringBuilder reversedWord = new StringBuilder();
            for (int characterIndex = words[index].length() - 1; characterIndex >= 0; characterIndex--) {
                reversedWord.append(words[index].charAt(characterIndex));
            }
            result.append(reversedWord);
            if (index < words.length - 1) {
                result.append(' ');
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseEachWord("hello club"));
    }
}

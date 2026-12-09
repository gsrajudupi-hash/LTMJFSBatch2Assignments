package leetCode;

public class MinimumWindowSubstring {

    public static void main(String[] args) {

        String s = "ADOBECODEBANC";
        String t = "ABC";

        if (s.length() < t.length()) {
            System.out.println("Minimum window = \"\"");
            return;
        }

        int[] requiredCharacters = new int[128];

        for (char character : t.toCharArray()) {
            requiredCharacters[character]++;
        }

        int left = 0;
        int matchedCharacters = 0;
        int minimumLength = Integer.MAX_VALUE;
        int minimumStart = 0;

        for (int right = 0; right < s.length(); right++) {

            char rightCharacter = s.charAt(right);

            if (requiredCharacters[rightCharacter] > 0) {
                matchedCharacters++;
            }

            requiredCharacters[rightCharacter]--;

            while (matchedCharacters == t.length()) {

                int currentLength = right - left + 1;

                if (currentLength < minimumLength) {
                    minimumLength = currentLength;
                    minimumStart = left;
                }

                char leftCharacter = s.charAt(left);
                requiredCharacters[leftCharacter]++;

                if (requiredCharacters[leftCharacter] > 0) {
                    matchedCharacters--;
                }

                left++;
            }
        }

        String result;

        if (minimumLength == Integer.MAX_VALUE) {
            result = "";
        } else {
            result = s.substring(
                    minimumStart,
                    minimumStart + minimumLength
            );
        }

        System.out.println("Minimum window = " + result);
    }
}

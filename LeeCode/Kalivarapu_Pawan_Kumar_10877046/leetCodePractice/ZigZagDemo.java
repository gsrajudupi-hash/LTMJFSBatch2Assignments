package leetCodePractice;

/**
 * Author  : Pawan Kumar
 * Date    : 02-12-2026
 * Time    : 22:03
 * Project : CoreJava
 *
 * Convert a given string into a zigzag pattern with a specified number of rows.
 * The string "PAYPALISHIRING" is written in a zigzag pattern on a given number of rows like
 * this: (you may want to display this pattern in a fixed font for better legibility)
 * P A H N
 * APLSIIG
 * Y I R
 * And then read line by line: "PAHNAPLSIIGYIR"
 * Write the code that will take a string and make this conversion given a number of rows:
 * string convert(string s, int numRows);
 *
 */
public class ZigZagDemo {
    public static String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean goingDown = false;

        for (char c : s.toCharArray()) {
            rows[currentRow].append(c);
            if (currentRow == 0 || currentRow == numRows - 1) {
                goingDown = !goingDown;
            }
            currentRow += goingDown ? 1 : -1;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }
        return result.toString();
    }

    public static void main(String[] args) {

        String s = "PAYPALISHIRING";
        int numRows = 3;
        String result = convert(s, numRows);
        System.out.println(result);
    }
}

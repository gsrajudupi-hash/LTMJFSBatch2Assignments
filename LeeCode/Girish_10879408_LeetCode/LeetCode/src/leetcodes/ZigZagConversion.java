package leetcodes;

import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:41:10 PM
* ProjectName	:LeetCode
*/
public class ZigZagConversion {

	public static String convert(String s, int numRows) {
        if (s == null
                || s.length() <= 1
                || numRows == 1
                || numRows >= s.length()) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean movingDown = false;

        for (int i = 0; i < s.length(); i++) {
            rows[currentRow].append(s.charAt(i));

            if (currentRow == 0 || currentRow == numRows - 1) {
                movingDown = !movingDown;
            }

            if (movingDown) {
                currentRow++;
            } else {
                currentRow--;
            }
        }

        StringBuilder result = new StringBuilder();

        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the string:");
        String input = scanner.nextLine();

        System.out.println("Enter the number of rows:");
        int numberOfRows = scanner.nextInt();

        if (numberOfRows <= 0) {
            System.out.println("The number of rows must be greater than zero.");
        } else {
            String result = convert(input, numberOfRows);
            System.out.println("Zigzag converted string: " + result);
        }

        scanner.close();
    }
}

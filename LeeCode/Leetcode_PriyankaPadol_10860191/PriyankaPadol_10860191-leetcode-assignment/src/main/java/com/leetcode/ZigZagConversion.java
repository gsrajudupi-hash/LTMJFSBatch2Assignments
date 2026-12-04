package com.leetcode;

public class ZigZagConversion {

    public static String convert(String s, int numRows) {

        // Special case
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];

        // Initialize each row
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean goingDown = false;

        // Process every character
        for (char ch : s.toCharArray()) {

            rows[currentRow].append(ch);

            // Change direction at first or last row
            if (currentRow == 0 || currentRow == numRows - 1) {
                goingDown = !goingDown;
            }

            if (goingDown) {
                currentRow++;
            } else {
                currentRow--;
            }
        }

        // Combine all rows
        StringBuilder result = new StringBuilder();

        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String s1 = "PAYPALISHIRING";

        System.out.println(convert(s1, 3));
        System.out.println(convert(s1, 4));
    }
}
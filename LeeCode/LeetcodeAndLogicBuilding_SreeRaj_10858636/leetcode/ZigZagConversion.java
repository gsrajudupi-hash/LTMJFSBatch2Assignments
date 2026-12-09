package leetcode;

/**
 * Convert a given string into a zigzag pattern with a specified number of rows.
 * The string "PAYPALISHIRING" is written in a zigzag pattern on a given number of rows like this: (you may want to
 * display this pattern in a fixed font for better legibility)
 *
 * P   A   H   N
 * A P L S I I G
 * Y   I   R
 * And then read line by line: "PAHNAPLSIIGYIR"
 */
public class ZigZagConversion {
    public static String convert(String s, int numRows)
    {
        if (s == null || s.length() == 0 || numRows <= 0)
        {
            return "";
        }
        if (numRows == 1 || numRows >= s.length())
        {
            return s;
        }
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++)
        {
            rows[i] = new StringBuilder();
        }
        int row = 0;
        int direction = 1;
        for (int i = 0; i < s.length(); i++)
        {
            rows[row].append(s.charAt(i));
            if (row == 0)
            {
                direction = 1;
            } else if (row == numRows - 1)
            {
                direction = -1;
            }
            row += direction;
        }
        StringBuilder result = new StringBuilder();
        for (StringBuilder line : rows)
        {
            result.append(line);
        }
        return result.toString();
    }
}

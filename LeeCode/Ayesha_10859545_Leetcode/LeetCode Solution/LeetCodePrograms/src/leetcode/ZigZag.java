package leetcode;

public class ZigZag {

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

        for (char ch : s.toCharArray()) {

            rows[currentRow].append(ch);

            if (currentRow == 0 || currentRow == numRows - 1) {
                goingDown = !goingDown;
            }

            if (goingDown) {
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

        String s1 = "PAYPALISHIRING";
        int numRows1 = 3;

        String s2 = "PAYPALISHIRING";
        int numRows2 = 4;

        String s3 = "A";
        int numRows3 = 1;

        System.out.println(convert(s1, numRows1));
        System.out.println(convert(s2, numRows2));
        System.out.println(convert(s3, numRows3));
    }
}
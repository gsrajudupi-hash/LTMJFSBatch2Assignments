package leetCode;

public class ZigZagConversion {

    public static void main(String[] args) {

        String s = "PAYPALISHIRING";
        int numRows = 3;

        if (numRows == 1 || numRows >= s.length()) {
            System.out.println("Converted string = " + s);
            return;
        }

        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean movingDown = false;

        for (char character : s.toCharArray()) {

            rows[currentRow].append(character);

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

        System.out.println("Converted string = " + result);
    }
}

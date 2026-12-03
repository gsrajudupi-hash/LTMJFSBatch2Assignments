package MD_EJAZ_10857494_Java_LeetCode;

import java.util.Scanner;

public class ZigZagConversion {
    public static String convertString(String str, int row){
        if(row==1 || row>str.length()){
            return str;
        }
        StringBuilder[] rows=new StringBuilder[row];
        for (int i = 0; i < row; i++) {
            rows[i] = new StringBuilder();
        }
        int currentRow=0;
        boolean goingDown=false;
        for(char ch : str.toCharArray()){
            rows[currentRow].append(ch);

            // Change direction at top or bottom
            if (currentRow == 0 ||
                    currentRow == row - 1) {
                goingDown = !goingDown;
            }

            if (goingDown) {
                currentRow++;
            } else {
                currentRow--;
            }
        }
        StringBuilder result = new StringBuilder();
        for (StringBuilder r : rows) {
            result.append(r);
        }
        return result.toString();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter a string : ");
        String str=sc.nextLine();
        System.out.println("Enter number of row of your choice");
        int row=sc.nextInt();
        System.out.println("The converted String to zig zag pattern is : "+convertString(str,row));
    }
}

package logicbuilding;

/**
 * @author 10858636
 * @date 26-11-2026 18:23
 * <p>
 * <p>
 * n=5
 * ****1****
 * ***121***
 * **12321**
 * *1234321*
 * 123454321
 */
public class NumberPyramid {
    public static void printPyramid(int n) {
        for (int row = 1; row <= n; row++) {
            for (int star = 1; star <= n - row; star++) {
                System.out.print("*");
            }
            for (int num = 1; num < row; num++) {
                System.out.print(num);
            }
            for (int num = row; num > 0; num--) {
                System.out.print(num);
            }
            for (int star = n + row; star <= (2 * n) - 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

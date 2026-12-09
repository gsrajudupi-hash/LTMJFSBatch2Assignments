package leetcode;

/**
 * @author 10858636
 * @date 27-11-2026 23:06
 */
public class IntegerWithEvenDigSum {
    public static int integerWithEvenDigitSum(int num) {
        int count = 0;
        for (int i = 1; i <= num; i++) {
            int sum = 0;
            int temp=i;
            while (temp> 0) {
                int dig = temp % 10;
                sum += dig;
                temp = temp / 10;
            }
            if (sum % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}

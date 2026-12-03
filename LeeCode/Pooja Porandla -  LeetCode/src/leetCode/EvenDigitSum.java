package leetCode;

public class EvenDigitSum {

    public static void main(String[] args) {

        int num = 30;
        int count = 0;

        for (int i = 1; i <= num; i++) {
            int n = i;
            int sum = 0;

            while (n > 0) {
                sum = sum + (n % 10);
                n = n / 10;
            }

            if (sum % 2 == 0) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}

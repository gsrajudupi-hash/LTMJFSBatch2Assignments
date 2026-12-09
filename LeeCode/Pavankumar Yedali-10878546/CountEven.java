public class CountEven {
    public int countEven(int num) {
        // Tracks how many numbers from 1 to num have an even digit sum
        int count = 0;

        // Check every integer from 1 through num inclusively
        for (int i = 1; i <= num; i++) {
            // Compute the sum of digits of i and check if it is even
            if (digitSum(i) % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    private int digitSum(int n) {
        // Accumulates each digit of n
        int sum = 0;

        // Extract digits from right to left until no digits remain
        while (n > 0) {
            // Get the last digit using modulo 10 and add to sum
            sum += n % 10;

            // Remove the last digit using integer division by 10
            n /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        CountEven solver = new CountEven();
        System.out.println(solver.countEven(4));  // Expected: 2 (2, 4)
        System.out.println(solver.countEven(30)); // Expected: 14 (2, 4, 6, 8, 11, 13, 15, 17, 19, 20, 22, 24, 26, 28)
    }
}
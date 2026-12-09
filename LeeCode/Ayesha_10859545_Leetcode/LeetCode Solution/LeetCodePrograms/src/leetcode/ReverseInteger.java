package leetcode;

public class ReverseInteger {
	public static int reverse(int x) {

        int reversed = 0;

        while (x != 0) {

            int digit = x % 10;

            // Check integer overflow
            if (reversed > Integer.MAX_VALUE / 10 ||
                (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            // Check integer underflow
            if (reversed < Integer.MIN_VALUE / 10 ||
                (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            reversed = reversed * 10 + digit;

            x = x / 10;
        }

        return reversed;
    }

    public static void main(String[] args) {

        int x1 = 123;
        int x2 = -123;
        int x3 = 120;
        int x4 = 1534236469;

        System.out.println(reverse(x1));
        System.out.println(reverse(x2));
        System.out.println(reverse(x3));
        System.out.println(reverse(x4));
    }
}


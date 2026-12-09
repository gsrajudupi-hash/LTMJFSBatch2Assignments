package leetcode;

public class ReverseInteger {

    public int reverse(int x) {
        int result = 0;

        while (x != 0) {

            int digit = x % 10;
            x = x / 10;

            // Check positive overflow
            if (result > Integer.MAX_VALUE / 10 ||
                (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            // Check negative overflow
            if (result < Integer.MIN_VALUE / 10 ||
                (result == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            result = result * 10 + digit;
        }

        return result;
    }

    public static void main(String[] args) {

        ReverseInteger obj = new ReverseInteger();

        System.out.println(obj.reverse(123));
        System.out.println(obj.reverse(-123));
        System.out.println(obj.reverse(120));
    }
}
public class ReverseInteger {

    public static int reverse(int x) {

        int reversed = 0;

        while (x != 0) {

            int digit = x % 10;
            x = x / 10;

            if (reversed > Integer.MAX_VALUE / 10 ||
                    (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }
            reversed = reversed * 10 + digit;
        }

        return reversed;
    }

    public static void main(String[] args) {

        System.out.println(reverse(123));
        System.out.println(reverse(-123));
        System.out.println(reverse(120));
    }
}

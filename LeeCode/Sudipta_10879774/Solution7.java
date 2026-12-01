class Solution7 {

    public static void main(String[] args) {
        Solution7 solution7 = new Solution7();
        System.out.println(solution7.reverse(-123));
    }
    public int reverse(int x) {
        int num = Math.abs(x);

        int rev = 0;

        while (num != 0) {
            int ld = num % 10;


            if (rev > (Integer.MAX_VALUE - ld) / 10) {
                return 0;
            }

            rev = rev * 10 + ld;
            num = num / 10;
        }

        return (x < 0) ? (-rev) : rev;
    }
}
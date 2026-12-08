package leetcode;

public class FibonacciNumber {

	public static int fib(int n) {

        if (n <= 1) {
            return n;
        }

        int first = 0;
        int second = 1;

        for (int i = 2; i <= n; i++) {

            int next = first + second;

            first = second;
            second = next;
        }

        return second;
    }

    public static void main(String[] args) {

        int n1 = 2;
        int n2 = 3;
        int n3 = 4;
        int n4 = 6;

        System.out.println(fib(n1));
        System.out.println(fib(n2));
        System.out.println(fib(n3));
        System.out.println(fib(n4));
    }
}

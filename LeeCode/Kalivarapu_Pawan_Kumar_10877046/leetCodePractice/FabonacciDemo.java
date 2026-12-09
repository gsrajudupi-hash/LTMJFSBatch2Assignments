package leetCodePractice;

/**
 * Author  : Pawan Kumar
 * Date    : 02-12-2026
 * Time    : 21:48
 * Project : CoreJava
 *
 * The Fibonacci numbers, commonly denoted F(n) form a sequence, called the Fibonacci
 * sequence, such that each number is the sum of the two preceding ones, starting from 0 and 1.
 * That is,
 * F(0) = 0, F(1) = 1
 * F(n) = F(n- 1) + F(n- 2), for n > 1.
 * Given n, calculate F(n)
 *
 */
public class FabonacciDemo {

    public static int fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }


    public static void main(String[] args) {

        int n = 5;
        int result = fib(n);
        System.out.println("Fibonacci of " + n + " is: " + result);

    }
}

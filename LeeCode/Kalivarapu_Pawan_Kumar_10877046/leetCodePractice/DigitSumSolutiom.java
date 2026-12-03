package leetCodePractice;

/**
 * Author  : Pawan Kumar
 * Date    : 02-12-2026
 * Time    : 21:39
 * Project : CoreJava
 *
 *  Count Integers with Even Digit Sum- https://leetcode.com/problems/count-integers-with
 * even-digit-sum
 *
 */
public class DigitSumSolutiom {

    public static int countEven(int num) {

        int count=0;

        for(int i=1;i<=num;i++){

            int sum=0;
            int temp=i;

            while(temp!=0){
                sum+=temp%10;
                temp=temp/10;
            }

            if(sum%2==0){
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int num=30;
        System.out.println(countEven(num));

    }
}

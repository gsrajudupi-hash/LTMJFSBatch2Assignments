package MD_EJAZ_10857494_Java_LeetCode;

import java.util.Scanner;

public class FibonacciNumber {
    public static int fibonacciNumber(int a){
        if(a==0){
            return 0;
        }
        if(a==1 || a==2){
            return 1;
        }
        int first=0;
        int second=1;
        for(int i=2;i<=a;i++){
            int next=first+second;
            first=second;
            second=next;
        }
        return second;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(fibonacciNumber(n));
    }
}

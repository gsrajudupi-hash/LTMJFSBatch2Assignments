package MD_EJAZ_10857494_Java_LeetCode;

import java.util.Scanner;

public class CountIntegerWithEvenDigitSum {
    public static boolean countEven(int n){
        int res=0;
        while(n>0){
            int rem=n%10;
            res=res+rem;
            n=n/10;
        }
        if(res%2==0){
            return true;
        }else{
            return false;
        }
    }
    public static int countOfEvenSum(int n){
        if(n==0 || n==1){
            return 0;
        }
        int count=0;

        for(int i=n;i>1;i--){
            if(countEven(i)){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please Enter a number of your choice");
        int n=sc.nextInt();
        System.out.println(countOfEvenSum(n));
    }
}

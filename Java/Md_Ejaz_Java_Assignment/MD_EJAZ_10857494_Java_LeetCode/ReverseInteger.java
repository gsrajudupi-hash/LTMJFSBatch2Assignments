package MD_EJAZ_10857494_Java_LeetCode;

import java.util.Scanner;

public class ReverseInteger {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter a number : ");
        int n=sc.nextInt();
        int a=n;
        int result=0;
        boolean sign=true;
        if(n<0){
            n=-1*n;
            sign=false;
        }
        while(n>0){
            int rem=n%10;
            result=result*10+rem;
            n=n/10;
        }
        if(sign){
            System.out.println("The integer after reversing the number : "+a+" is "+result);
        }else{
            System.out.println("The integer after reversing the number : "+a+" is -"+result);
        }
    }
}

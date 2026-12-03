package MD_EJAZ_10857494_Java_LeetCode;

import java.util.Scanner;

public class CheckPalindromicString {
    public static boolean checkString(String str1){
        int i=0;
        int j=str1.length()-1;
        while(i<j){
            if(str1.charAt(i)!=str1.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter a string");
        String str=sc.nextLine();
        String str1=str.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        if(checkString(str1)){
            System.out.println("The given string is a palindrome");
        }else{
            System.out.println("The entered string is not a palindrome");
        }
    }
}

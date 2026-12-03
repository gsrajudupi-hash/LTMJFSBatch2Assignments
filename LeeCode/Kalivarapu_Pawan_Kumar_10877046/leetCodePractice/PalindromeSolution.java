package leetCodePractice;

/**
 * Author  : Pawan Kumar
 * Date    : 25-11-2026
 * Time    : 10:15
 * Project : CoreJava
 *
 */



public class PalindromeSolution {

    public boolean isPalindrome(String sentence){

        String str = sentence.replaceAll("[^a-zA-z0-9]","");

        String str1=str.toLowerCase();

        boolean isPelindrome = false;

        StringBuilder sb=new StringBuilder(str1);

        if(str1.equals(sb.reverse().toString())){
            isPelindrome=true;
        }

        return isPelindrome;
    }

    public static void main(String[] args) {


        PalindromeSolution sol = new PalindromeSolution();
        String sentence="A man, a plan, a canal: Panama";

        System.out.println("Checking pelindrome :" + sol.isPalindrome(sentence));


    }
}

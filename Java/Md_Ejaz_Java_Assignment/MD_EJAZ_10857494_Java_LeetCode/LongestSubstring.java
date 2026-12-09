package MD_EJAZ_10857494_Java_LeetCode;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class LongestSubstring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str =sc.nextLine();
        System.out.println(longestNonRepeating(str));
    }

    private static int longestNonRepeating(String str) {
        if(str.isEmpty()){
            return -1;
        }
        int max=0;
        int left=0;
        Set<Character> set=new HashSet<>();
        for(int i=0;i<str.length();i++){
            while (set.contains(str.charAt(i))) {
                set.remove(str.charAt(left));
                left++;
            }
            set.add(str.charAt(i));
            max=Math.max(max,i-left+1);
        }
        return max;
    }
}

package MD_EJAZ_10857494_Java_LeetCode;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MinimumWindowSubstring {
    public static String minWindow(String str, String tar){
        if(str.isEmpty() || tar.isEmpty()|| tar.length()>str.length()){
            return "";
        }
        Map<Character,Integer> minimumCount=new HashMap<>();
        //Keeping the count of minimum required char from tar to str
        for(char t:tar.toCharArray()){
            minimumCount.put(t,minimumCount.getOrDefault(t,0)+1);
        }

        Map<Character,Integer> window=new HashMap<>();
        int size=minimumCount.size();
        int left=0;
        int formed=0;
        int minLength = Integer.MAX_VALUE;
        int minStart = 0;
        for(int right=0;right<str.length();right++){
            char current=str.charAt(right);
            window.put(current, window.getOrDefault(current,0)+1);
            if(minimumCount.containsKey(current) && window.get(current).intValue()== minimumCount.get(current).intValue()){
                formed++;
            }
            while(formed==size){
                if(right-left+1<minLength){
                    minLength=right-left+1;
                    minStart=left;
                }
                char leftCharacter = str.charAt(left);

                window.put(
                        leftCharacter,
                        window.get(leftCharacter) - 1
                );

                // Did removing leftCharacter make the window invalid?
                if (minimumCount.containsKey(leftCharacter) && window.get(leftCharacter)
                        < minimumCount.get(leftCharacter)) {
                    formed--;
                }
                left++;
            }
        }
        if (minLength == Integer.MAX_VALUE) {
            return "";
        }
        return str.substring(minStart, minStart + minLength);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String tar=sc.nextLine();
        System.out.println(minWindow(str,tar));
    }
}

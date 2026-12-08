package com.example.LeetCode;

public class WindowSubstring {

    public static String minWindows(String s, String t){
        if(s.length() < t.length()){
            return "";
        }

        int[] frequency = new int[128];
        for(char c : t.toCharArray()){
            frequency[c]++;
        }
        int required = t.length();
        int left = 0, start = 0;
        int minLength = Integer.MAX_VALUE;

        for(int right = 0; right < s.length(); right++){

            char current = s.charAt(right);
            if(frequency[current] > 0){
                required--;
            }
            frequency[current]--;

            while(required == 0){
                int windowLength = right - left + 1;
                if(windowLength < minLength){
                    minLength = windowLength;
                    start = left;
                }

                char leftChar = s.charAt(left);
                frequency[leftChar]++;
                if(frequency[leftChar] > 0){
                    required++;
                }
                left++;
            }
        }
        if(minLength == Integer.MAX_VALUE){
            return "";
        }
        return s.substring(start, start + minLength);
    }

    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        String result = minWindows(s, t);
        System.out.println(result);
    }
}

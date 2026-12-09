package MD_EJAZ_10857494_Java_LeetCode;

import java.util.Scanner;
import java.util.Stack;

public class ValidParanthesis {
    private static boolean checkValid(String str) {
        if(str.isEmpty()){
            return true;
        }
        Stack<Character> st=new Stack<>();
        for(char ch:str.toCharArray()){
            if(ch=='{' || ch=='[' || ch=='('){
                st.push(ch);
            }else{
                if(st.isEmpty()){
                    return false;
                }
                char top= st.pop();
                if(ch==')' && top!='(' || ch==']' && top!='[' || ch=='}' && top!='{' ){
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Please give combination of paranthesis");
        String str=sc.nextLine();
        System.out.println(checkValid(str));
    }

}

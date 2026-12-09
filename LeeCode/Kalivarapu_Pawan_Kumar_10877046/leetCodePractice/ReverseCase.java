package leetCodePractice;

/**
 * Author  : Pawan Kumar
 * Date    : 25-11-2026
 * Time    : 10:44
 * Project : CoreJava
 *
 */
public class ReverseCase {

    public static Integer reverseNumber(int number){

        int reversedNumber=0;

        while(number!=0){
            int remember=number%10;
            number=number/10;
            reversedNumber=remember+reversedNumber*10;
        }
        return reversedNumber;
    }

    public static void main(String[] args) {

        int number=-457;
        System.out.println(reverseNumber(number));

    }
}

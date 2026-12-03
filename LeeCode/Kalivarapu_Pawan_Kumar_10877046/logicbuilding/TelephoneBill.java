package logicbuilding;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Author  : Pawan Kumar
 * Date    : 01-12-2026
 * Time    : 23:13
 * Project : CoreJava
 *
 */
public class TelephoneBill {

   static int[] bill(int[] input1,int input2){
       double spentAmount=input1[0]*0.25 + input1[1]*1+ input1[2]*10;
       if(spentAmount<input2){
           return new int[]{0,(int)spentAmount};
       }else{
           return new int[]{1,(int)(spentAmount-input2)};
       }
   }

    public static void main(String[] args) {

        System.out.println(Arrays.toString(bill(new int[] { 100, 100, 100 }, 1200)));
        System.out.println(Arrays.toString(bill(new int[] { 100, 100, 200 }, 1200)));
    }
}

package MD_EJAZ_10857494_Java_LeetCode;

import java.util.Arrays;
import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array of your choice");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements of the array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the target number : ");
        int target=sc.nextInt();
        System.out.println(Arrays.toString(twoSum(arr, target)));
    }

    private static int[] twoSum(int[] arr,int k) {
        for(int i=0;i<arr.length;i++){
            for(int j=0;i<arr.length;j++){
                if(arr[i]+arr[j]==k){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}

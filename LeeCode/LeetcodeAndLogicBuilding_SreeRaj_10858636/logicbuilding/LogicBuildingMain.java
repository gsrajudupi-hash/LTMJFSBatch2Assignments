package logicbuilding;

import collectionsdemo.BankingSystem;
import leetcode.LongestSubstring;
import logicbuilding.bankingsystem.BankingSystemDemo;
import logicbuilding.employeemanagementsystem.EmpManagementSystem;
import logicbuilding.librarymanagementsystem.LibManagementSystem;

import java.util.Arrays;

/**
 * @author 10858636
 * @date 26-11-2026 18:14
 */
public class LogicBuildingMain {
    public static void main(String[] args) {
        //1. FizzBuzz
        FizzBuzz.fizzbuzz(25);

        //2. Number Pyramid
        NumberPyramid.printPyramid(4);

        //3. Collatz Sequence
        CollatzSequence.collatzSequence(16);

        //4. Rotate Array
        RotateArray.rotateArray(new int[]{1, 2, 3, 4, 5}, 2);

        //5. Telephone bill
        int[] out = TelephoneBill.teleBill(new int[]{100, 100, 200}, 1200);
        System.out.println(Arrays.toString(out));

        //6. Chemical Factory
        ChemicalFactory.countExplosivePairs(4,new String[]{"int", "niitnt", "hacker", "hackhackerer"});

        //7. Longest substring without repeating characters
        LongestSubstring.longestSubstringWithoutRepeatingChar("abcabcbb");

        //8. Library Management System
        LibManagementSystem.libraryManagementSystem();

        //9. Employee Management System
        EmpManagementSystem.empManagementSystem();

        //10. Banking System
        BankingSystemDemo.bankingSystem();

    }
}

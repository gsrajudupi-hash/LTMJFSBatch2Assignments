package logicbuilding;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Author  : Pawan Kumar
 * Date    : 03-12-2026
 * Time    : 20:23
 * Project : CoreJava
 *
 */
public class ChemicalFactory {
    static String sorted(String s) {
        char[] c = s.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }


    static int countExplosivePairs(String[] chem) {
        Map<String, Integer> freq = new HashMap<>();
        for (String s : chem)
            freq.merge(sorted(s), 1, Integer::sum);
        int pairs = 0;
        for (String x : chem)
            pairs += freq.getOrDefault(sorted(x + x), 0);
        return pairs;
    }

    public static void main(String[] args) {
        System.out.println(countExplosivePairs(new String[] { "hacker", "int", "niitnt", "hackhackerer", "long" })); // 2
        System.out.println(countExplosivePairs(new String[] { "medium", "easy", "yeasseya" })); // 1
    }
}

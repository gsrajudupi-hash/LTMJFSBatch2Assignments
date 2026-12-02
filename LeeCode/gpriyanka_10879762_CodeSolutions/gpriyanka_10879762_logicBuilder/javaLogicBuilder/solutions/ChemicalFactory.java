package javaLogicBuilder.solutions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ChemicalFactory {
	static String sorted(String s) {
		char[] c = s.toCharArray();
		Arrays.sort(c);
		return new String(c);
	}

	// y is explosive with x <=> sorted(y) == sorted(x + x)
	// Since |y| = 2|x| the pair is unordered-unique, so count each x against the
	// multiset of signatures.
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

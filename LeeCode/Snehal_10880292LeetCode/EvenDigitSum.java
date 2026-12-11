package leetcode;

public class EvenDigitSum {
	public static int countEven(int num) {
		int count = 0;
		for (int i = 1; i <= num; i++) {
			int n = i, sum = 0;
			while (n > 0) {
				sum += n % 10;
				n /= 10;
			}
			if (sum % 2 == 0)
				count++;
		}
		return count;
	}

	public static void main(String[] args) {
		System.out.println(countEven(30));
	}
}
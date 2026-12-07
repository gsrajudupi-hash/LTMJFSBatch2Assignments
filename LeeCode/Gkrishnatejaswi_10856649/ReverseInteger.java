package coding;

public class ReverseInteger {

	public static void main(String[] args) {
		        int x = 123;
		        int result = 0;
		        while (x != 0) {
		            int digit = x % 10;
		            x = x / 10;
		            if (result > Integer.MAX_VALUE / 10 ||
		               (result == Integer.MAX_VALUE / 10 && digit > 7)) {
		                result = 0;
		                break;
		            }
		            if (result < Integer.MIN_VALUE / 10 ||
		               (result == Integer.MIN_VALUE / 10 && digit < -8)) {
		                result = 0;
		                break;
		            }
		            result = result * 10 + digit;
		        }
		        System.out.println(result);
		   

	}

}

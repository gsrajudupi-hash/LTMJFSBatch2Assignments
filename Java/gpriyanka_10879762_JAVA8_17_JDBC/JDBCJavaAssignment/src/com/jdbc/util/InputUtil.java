package com.jdbc.util;

import java.math.BigDecimal;
import java.util.Scanner;

/** Console input helpers that keep asking until the input is valid. */
public final class InputUtil {

	private static final Scanner SC = new Scanner(System.in);

	private InputUtil() {
	}

	public static String readString(String prompt) {
		while (true) {
			System.out.print(prompt);
			String s = SC.nextLine().trim();
			if (!s.isEmpty()) {
				return s;
			}
			System.out.println("  ! Input cannot be empty.");
		}
	}

	/** Returns "" if the user just presses Enter. */
	public static String readOptional(String prompt) {
		System.out.print(prompt);
		return SC.nextLine().trim();
	}

	public static int readInt(String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				return Integer.parseInt(SC.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("  ! Please enter a whole number.");
			}
		}
	}

	public static BigDecimal readDecimal(String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				BigDecimal value = new BigDecimal(SC.nextLine().trim());
				if (value.signum() < 0) {
					System.out.println("  ! Value cannot be negative.");
					continue;
				}
				return value;
			} catch (NumberFormatException e) {
				System.out.println("  ! Please enter a valid number, e.g. 149.50");
			}
		}
	}

	public static boolean readYesNo(String prompt) {
		while (true) {
			System.out.print(prompt + " (y/n): ");
			String s = SC.nextLine().trim().toLowerCase();
			if (s.equals("y") || s.equals("yes")) {
				return true;
			}
			if (s.equals("n") || s.equals("no")) {
				return false;
			}
			System.out.println("  ! Please answer y or n.");
		}
	}
}

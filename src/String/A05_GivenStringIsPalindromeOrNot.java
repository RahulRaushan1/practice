package String;

public class A05_GivenStringIsPalindromeOrNot {
	public static void main(String[] args) {

		String s = "Rahul";
		String r = "luhaR";

		if (isPalindrome(s, r)) {
			System.out.println("It is Palindrome . ");
		} else {
			System.out.println("Not a palindrome.");
		}
	}

	private static boolean isPalindrome(String s, String r) {
		StringBuilder sb = new StringBuilder(s);
		sb.reverse();
		if (sb.toString().equals(r))
			return true;
		else
			return false;
	}

	/*
	private static boolean isPalindrome(String s, String r) {
		if (s.length() != r.length())
			return false;
	
		for (int i = 0; i <= s.length() - 1; i++) {
			if (s.charAt(i) != r.charAt(s.length() - i - 1)) {
				return false;
			}
	
		}
		return true;
	}
	*/

}

package recursion2;

public class A12_PalindromeNumber {
	public static void main(String[] args) {
		int n= 1215;
		
		if( isPalindrome(n)) {
			System.out.println(n + " is Palindrome.");
		}
		else {
			System.out.println("Not Palindrome.");
		}
	}
	
	private static boolean isPalindrome(int n) {
		int ori = n;
		int rev = 0;
		
		while(n>0) {
			int digit = n%10;
			rev = rev * 10 + digit;
			n = n/10;
		}
		return ori== rev;
	}
}

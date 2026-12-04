package String;

public class A22_LongestPalindromeSubstring {
	public static void main(String[] args) {
		String str = "abcaabaa";
		
		String longPalind="";
		
		for(int i=0;i<str.length();i++ ) {
			for(int j=i+1;j<=str.length();j++) {  // donot think it will go ArrayIndexOutOfBound , substring internally uses j-1
			String s = str.substring(i,j);
			  if(isPalindrome(s)) {
				  if(s.length()>longPalind.length())
				  longPalind=s;
			  }
			}
		}
		System.out.println(longPalind);
	}

	private static boolean isPalindrome(String str) {
		int left =0;
		int right = str.length()-1;
		while(left<=right) {
			if(str.charAt(left)==str.charAt(right)) {
				left++;
				right--;
			}
			else return false;
			
		}
		return true;
	}
}

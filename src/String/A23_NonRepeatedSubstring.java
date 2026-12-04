package String;

import java.util.HashSet;

public class A23_NonRepeatedSubstring {
	public static void main(String[] args) {
		String str= "abcdafangpfhsnyoh";
		
		String longNonrepeat="";
		
		for(int i=0;i<str.length();i++) {
			for(int j=i;j<=str.length();j++) {
				String s= str.substring(i,j);
				if(isUnique(s)) {
					if(s.length()>longNonrepeat.length()) {
						longNonrepeat=s;
					}
				}
			}
		}
		System.out.println(longNonrepeat);
	}

	private static boolean isUnique(String s) {
		HashSet<Character> set = new HashSet<>();
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(set.contains(ch)) {
				return false;
			}
			else {
				set.add(ch);
			}
			
		}
		return true;
	}
}

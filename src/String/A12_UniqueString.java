package String;

import java.util.TreeSet;

public class A12_UniqueString {
	public static void main(String[] args) {
		String s = "Raahul";
		TreeSet<Character> ts = new TreeSet<>();

		for (int i = 0; i < s.length(); i++) {
			ts.add(s.charAt(i));
		}

		if (ts.size() == s.length()) {
			System.out.println("Unique Number");
		} else {
			System.out.println("Not Unique");
		}
	}
}

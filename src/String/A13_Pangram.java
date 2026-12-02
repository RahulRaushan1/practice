package String;

import java.util.TreeSet;

public class A13_Pangram {
	public static void main(String[] args) {
		String s = "A quick brown fox jumps over the lazy dog";
		String s1 = s.toLowerCase().replaceAll("\\s", "");
		TreeSet<Character> ts = new TreeSet<>();

		for (int i = 0; i < s1.length(); i++) {
			ts.add(s1.charAt(i));
		}

		if (ts.size() == 26) {
			System.out.println("Pangram");
		} else {
			System.out.println("Not a Pangram");
		}

	}
}

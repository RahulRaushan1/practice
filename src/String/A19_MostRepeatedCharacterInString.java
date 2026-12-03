package String;

import java.util.HashMap;
import java.util.Map;

public class A19_MostRepeatedCharacterInString {
	public static void main(String[] args) {
		String s = "abacaaghhei";
		int maxOccu = 0;
		int maxOccuChar = s.charAt(0);

		HashMap<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (Map.Entry<Character, Integer> m : map.entrySet()) {
			if (m.getValue() > maxOccu) {
				maxOccu = m.getValue();
				maxOccuChar = m.getKey();
			}
		}

		System.out.println("The Most Repeating Character is : " + (char)maxOccuChar);
	}
}

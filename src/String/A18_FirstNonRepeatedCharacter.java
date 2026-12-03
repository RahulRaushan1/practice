package String;

import java.util.LinkedHashMap;
import java.util.Map;

public class A18_FirstNonRepeatedCharacter {
	

	public static void main(String[] args) {
		String s = "abacdde";
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for(Map.Entry<Character,Integer> m : map.entrySet())
			if(m.getValue()==1) {
			System.out.println(m.getKey()+ "--->"+ m.getValue());
			break;
			}
	}
	

	
}

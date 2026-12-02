package String;

import java.util.HashMap;
import java.util.Map;

// Finding Unique Character Using inbuild function  :   HashMap


public class A16_UniqueCharacters {
	public static void main(String[] args) {
		String s = "Rahul Raushan";
		s = s.replaceAll("\\s", "");

		HashMap<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < s.length(); i++) {
			Character ch = s.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		for (Map.Entry<Character, Integer> m : map.entrySet()) {
			//System.out.print(m.getKey() + " : " + m.getValue() + ",");

			if (m.getValue() == 1) {
				System.out.print(m.getKey() + ", ");
			}
		}
	}
	
}	
	


// Without using inbuilt methods or HashMap

/*
public class A16_UniqueCharacters{
	public static void main(String[] args) {
		String s = "RahulRaushan";
		int [] arr = new int[128];  // there are 128 characters in java
		for(int i=0;i<=s.length()-1;i++) {
			arr[s.charAt(i)]++;
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==1)
			System.out.println((char)i);
		}
	}
}

*/


package String;



import java.util.HashMap;
public class A15_FrequencyOfEachCharacter {
	public static void main(String[] args) {
		String s = "Rahul Raushan";

		HashMap<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < s.length(); i++) {
			Character ch = s.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		System.out.println(map);
	}
}

// Method 2 : Using Frequency Array

/*
 
public class A15_FrequencyOfEachCharacter {
	public static void main(String[] args) {
		int [] freq = new int[128];
		
		String str = "rahulraushan";
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			freq[ch]++;
		}
		
		for(int i=0;i<128;i++) {
			if(freq[i]!=0) {
				System.out.println((char)i +"---->"+ freq[i]);
			}
		}
	}

*/

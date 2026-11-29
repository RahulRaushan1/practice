package String;

public class A03_NoOfConsonantAndVowel {
	public static void main(String[] args) {
		String s = "Rahul@12shuABC";

		int vowel = 0;
		int consonant = 0;

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);

			if (Character.isLetter(ch)) {
				if (("aeiouAeiOU").indexOf(ch) != -1)
					vowel++;
				else
					consonant++;
			}
		}
		System.out.println("No of Vowels are :" + vowel);
		System.out.println("No of consonant : " + consonant);
	}
}

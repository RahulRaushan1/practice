package String;

public class A02_NoOfAlphabetsDigitsAndSpecialCharacters {
	public static void main(String[] args) {
		String s = "Abc@1209 *&234";
		int alphabet = 0, digits = 0, specialCharacter = 0;

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);

			if (Character.isDigit(ch))
				digits++;
			else if (Character.isLetter(ch))
				alphabet++;
			else if (ch != ' ')
				specialCharacter++;
		}
		System.out.println("No of Alphabets : " + alphabet);
		System.out.println("No of Digits : " + digits);
		System.out.println("No of Special Characters " + specialCharacter);
	}
}

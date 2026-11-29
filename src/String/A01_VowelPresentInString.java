package String;

public class A01_VowelPresentInString {
	public static void main(String[] args) {
		String s = "AcbciouEvbhi";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);

			if (("aeiouAEIOU").indexOf(ch) != -1) {
				System.out.print(ch + " ");
			}
		}
	}
}

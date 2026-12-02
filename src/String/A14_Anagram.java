package String;

public class A14_Anagram {
	public static void main(String[] args) {
		String s1 = "anagram";
		String s2 = "naagram";

		System.out.println(isAnagram(s1, s2));
	}

	private static boolean isAnagram(String s1, String s2) {
		if (s1.length() != s2.length())
			return false;
		int[] arr = new int[26];

		for (int i = 0; i < s1.length(); i++) {
			arr[s1.charAt(i) - 'a']++;
			arr[s2.charAt(i) - 'a']--;
		}

		for (int ele : arr) {
			if (ele != 0)
				return false;
		}
		return true;

	}
}

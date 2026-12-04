package String;

public class A26_FindSmallestAndLargestWordInSentence {
	public static void main(String[] args) {
		String str = "Ram is an Excellent boy";
		String small= str;
		String large= "";

		
		String [] arr = str.split(" ");
		for(String s : arr) {
			if(s.length()<small.length()) {
				small = s;
			}
			if(s.length()>large.length()) {
				large = s;
			}
		}
		System.out.println("Largest Word is :"+ large);
		System.out.println("Smallest Word is :" +small);
		
	}
}

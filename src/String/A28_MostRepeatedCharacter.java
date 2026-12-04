package String;

public class A28_MostRepeatedCharacter {
	public static void main(String[] args) {
		String str ="aabbbbbbaacccccccccbb";
		int count=1;
		int largeCount=0;
		for(int i =0;i<str.length()-1;i++) {
			if(str.charAt(i)==str.charAt(i+1)) {
				count++;
				if(count>largeCount) {
					largeCount=count;
				}
				
			}
			else {
				count=1;
			}
		}
		System.out.println(largeCount);
	}
}

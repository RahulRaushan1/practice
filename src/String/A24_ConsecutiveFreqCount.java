package String;

//   Input --> "aaabbccaa"

//   Output--> "a3b2c2a2"

public class A24_ConsecutiveFreqCount {

	public static void main(String[] args) {
		
		String str = "aaabbccaaeef";
		
		int count=1;
		
		for(int i=1;i<str.length();i++) {
			if(str.charAt(i)==str.charAt(i-1)) {
				count++;
				
			}
			else {
				System.out.println(str.charAt(i-1)+"-->" +count);
				count=1;
				
			}
						
		}
		System.out.println(str.charAt(str.length()-1)+"-->"+ count);
	}
}

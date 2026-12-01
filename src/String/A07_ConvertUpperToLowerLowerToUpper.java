package String;

public class A07_ConvertUpperToLowerLowerToUpper {
	public static void main(String[] args) {
		String str = "ahrRAhujhRh";
		
		String res ="";
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(Character.isUpperCase(ch)) {
				res += Character.toLowerCase(ch);
			}
			else {
				res += Character.toUpperCase(ch);
			}
		}
		System.out.println(res);
	}
}

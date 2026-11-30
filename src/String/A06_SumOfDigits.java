package String;

public class A06_SumOfDigits {
  public static void main(String[] args) {
	String str = "rah12@87#99";
	int sum =0;
	for(int i =0;i<str.length();i++) {
		char ch = str.charAt(i);
		if(Character.isDigit(ch)) {
			sum += ch-48;
		}
	}
	System.out.println(sum);
}
}

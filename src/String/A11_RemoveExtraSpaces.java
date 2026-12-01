package String;

public class A11_RemoveExtraSpaces {

	public static void main(String[] args) {
		String str = " Hey You are Ram ";
		
		 str = str.trim().replaceAll("\\s","");
		 
		 System.out.println(str);
	
	}

}

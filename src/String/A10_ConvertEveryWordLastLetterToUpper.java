package String;

public class A10_ConvertEveryWordLastLetterToUpper {
	public static void main(String[] args) {
		String str = "ram is good boy";
		
		String result="";
		String[] arr = str.split(" ");
		
		
		for(int i=0;i<arr.length;i++) {
			result +=convertLastLetterToUpper(arr[i])+" ";
		}
		System.out.println(result.trim());
	}

	private static String convertLastLetterToUpper(String str) {
		str = str.toLowerCase();
		char [] arr = str.toCharArray();
		arr[arr.length-1]= Character.toUpperCase(arr[arr.length-1]);
		return new String (arr);
	}
}

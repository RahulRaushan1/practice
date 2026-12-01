package String;

public class A09_SwapFirstAndLastLetterOfEveryWord {
	public static void main(String[] args) {
		String str = "Ram is a good boy";
		String res="";
		
		String [] arr = str.split(" ");
		for(int i=0;i<arr.length;i++) {
			
		  res=res+	reverseFirstAndLast(arr[i])+ " ";
			 
		}
		System.out.println(res.trim());
	}

	private static String reverseFirstAndLast(String str) {
		char [] arr= str.toCharArray();
		char temp=arr[0];
		arr[0] = arr[arr.length-1];
		arr[arr.length-1]=temp;
		
		return new String (arr);
		
	}
}

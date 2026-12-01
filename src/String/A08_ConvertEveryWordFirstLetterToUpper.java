package String;

public class A08_ConvertEveryWordFirstLetterToUpper {
	public static void main(String[] args) {
		String str = "ram is a very good boy";
		
		
		char [] arr= str.toCharArray();
		for(int i=0;i<arr.length;i++) {
			if(i==0 || arr[i-1]==' ') {
				 arr[i] = Character.toUpperCase(arr[i]);
			}
		}
		String res = new String (arr);
		System.out.println(res);
	}
}

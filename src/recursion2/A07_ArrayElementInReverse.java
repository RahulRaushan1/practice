package recursion2;

public class A07_ArrayElementInReverse {
 public static void main(String[] args) {
	int [] arr = {23,45,62,1,400};
	
	reverseElement(arr,0);
}
 private static void reverseElement(int [] arr, int n) {
	 if (n==arr.length) {
		 return ;
	 }
	 reverseElement(arr, n+1);
	 System.out.print(arr[n]+" ");
 }
}

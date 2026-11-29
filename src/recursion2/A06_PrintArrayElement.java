package recursion2;

public class A06_PrintArrayElement {
	public static void main(String[] args) {
		int[] arr = { 10, 2, 4, 56, 78, 330 };

		printElement(arr,0);
	}
	private static void printElement(int [] arr, int n) {
		if(n==arr.length) return ;
		System.out.print(arr[n]+" ");
		printElement(arr,n+1);
		
	}
}

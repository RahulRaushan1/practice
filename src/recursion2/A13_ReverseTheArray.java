package recursion2;

import java.util.Arrays;

public class A13_ReverseTheArray {
	public static void main(String[] args) {
		int [] arr = {23,56,3,4,8,31};
		
		reverse(arr,0,arr.length-1);
		System.out.println(Arrays.toString(arr));
	}
	private static void reverse(int [] arr, int i,int j) {
		if(i>j) {
			return ;
		}
		
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
		
		reverse(arr,i+1,j-1);
	}
}

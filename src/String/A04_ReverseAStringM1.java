package String;

public class A04_ReverseAStringM1 {
	public static void main(String[] args) {
		String s = "Rahul";

		// NOTE : Method 1 to Reverse String 
		/*
				StringBuilder sb = new StringBuilder(s).reverse();
				System.out.println(sb);
				
		*/

		// Method 2 
		/*
				StringBuilder sb = new StringBuilder("");
				for (int i = s.length() - 1; i >= 0; i--) {
					sb.append(s.charAt(i));
				}
				System.out.println(sb);
		*/

		// Method 3

		char[] arr = s.toCharArray();
		int left = 0, right = s.length() - 1;
		while (left < right) {
			char temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
		String rev = new String(arr);
		System.out.println(rev);

	}
}

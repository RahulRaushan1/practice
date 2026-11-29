package recursion2;

public class A11_ReverseNumber {
public static void main(String[] args) {
	int num = 123;
	System.out.println(reverse(num,0));
}


//    Using Number System:
/*   
   private static int reverse(int num) {
	   int reverse = 0;
	   while(num>0) {
		   int digit = num%10;
		   reverse = reverse *10 + digit;
		   num=num/10;
	   }
	   return reverse;
   }
   
*/  
// Using Recursion
  private static int reverse(int num, int rev) {
	  if(num ==0) return rev;
	  rev = rev * 10 + num % 10;
	  return reverse(num/10,rev);
  }
    
}






























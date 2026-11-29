package recursion2;

public class A01_PrintingHiFiveTimes {
 public static void main(String[] args) {
	int n =5; 
	print(n);
}
 private static void print(int n) {
	 if(n==0) {
		 return ;
	 }
	 System.out.println("hi");
	 print(n-1);
 }
}

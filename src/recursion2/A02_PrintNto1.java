package recursion2;

public class A02_PrintNto1 {
  public static void main(String[] args) {
	int n =5;
	
	print(n);
}
  private static void print(int n ) {
	  if(n==0) return ;
	  
	  System.out.print(n + " ");
	  print(n-1);
  }
  
}

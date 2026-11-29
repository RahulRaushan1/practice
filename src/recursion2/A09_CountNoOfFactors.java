package recursion2;

public class A09_CountNoOfFactors {
  public static void main(String[] args) {
	int n =20 ;
	count(n,1,0);
			
}
  private static void  count(int n,int i,int count) {
	  if(i>n/2) {
		  
		  return; 
	  }
	  if(n%i==0) count++;
	  count(n,i++,count);
  }
}

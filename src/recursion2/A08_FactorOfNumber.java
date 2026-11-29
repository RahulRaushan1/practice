package recursion2;

public class A08_FactorOfNumber {
	public static void main(String[] args) {
		int n =10;
		
		factor(n ,1);
	}
	private static void factor(int n ,int i) {
		if(i>n) return ;
		
		if(n%i==0) {
			System.out.print(i+" ");
		}
		
		factor(n,i+1);
		
	}
}

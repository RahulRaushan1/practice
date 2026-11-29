package recursion2;

public class A10_IsPrime {
public static void main(String[] args) {
	int n=12;
	if(isPrime(n, 2)) {
		System.out.println(n + " is Prime Number.");
	}
	else {
		System.out.println(n + " is not Prime Number.");
	}
}
private static boolean isPrime(int n ,int i) {
	if(i>n/2) return true;
	
	if(n%i==0) return false;
	return isPrime(n,i+1);
}
}

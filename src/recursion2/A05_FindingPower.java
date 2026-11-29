package recursion2;

public class A05_FindingPower {
	public static void main(String[] args) {
		int base =2,exponent =3;
		
		System.out.println(power(base,exponent));
	}
	private static int power (int base,int exponent) {
		if(exponent == 1) return base;
		
		return base * power(base, exponent-1);
	}
}


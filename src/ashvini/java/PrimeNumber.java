package ashvini.java;

public class PrimeNumber {
	public static void main(String[] args) {
		int n=115;
		boolean a=true;
		for(int i=2;i<=n;i++) {
		if(n%i==0) {
			a=false;
			break;
			
		}
		System.out.println(n+(a && n>1?"is prime number":"is not prime number"));
	}

}}

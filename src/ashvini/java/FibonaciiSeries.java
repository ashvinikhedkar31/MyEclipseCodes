package ashvini.java;

public class FibonaciiSeries {
	public static void main(String[] args) {
		int n=30,a=0,b=1;
		System.out.println( a+""+b+"");
		for(int i=1;i<n;i++){
			int c=a+b;
			a=b;
			b=c;
			System.out.println(c+"");
		} 
	}

}

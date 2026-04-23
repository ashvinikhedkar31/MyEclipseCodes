package ashvini.java;
public class Exceptionhandling {
public static void main(String[] args) {
	System.out.println("main thred started");
	int a=10;
	int b=2;
	try {
	int c=a/b;
	System.out.println(c);
    }catch(ArithmeticException e) {
	e.printStackTrace();
    }
	System.out.println("main thred ended");
	System.out.println(10/0);
	throw new ArithmeticException("/by zero");
	
}
}
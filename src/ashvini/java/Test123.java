package ashvini.java;

public class Test123 { 
	public void m1(int i) {
		System.out.println("int arg method");
	}
	public void m1 (float f ) {
		System.out.println("float arg method");
	}
	public static void main(String[] args) {
		Test123 ts=new Test123();
		ts.m1(10);
		ts.m1(10.5f);
		ts.m1('s');
		
	}

}

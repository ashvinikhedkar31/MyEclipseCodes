package ashvini.java;

public class Test2 {
	public void m1 (Object O) {
		System.out.println("Object-version");
	}
	public void m1 (String S) {
		System.out.println("String-versiom");
	}
	public static void main (String[] args) {
		Test2 t=new Test2();
		t.m1(new Object());
		t.m1("ashvini");
		t.m1(null);
	}

}

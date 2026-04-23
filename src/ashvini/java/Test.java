package ashvini.java;

public class Test {
	public void m1(String s)
	{
		System.out.println("String-version");
	}
	public void m1( StringBuffer s)
	{
		System.out.println("StringBuffer-version");
	}
	public static void main(String[]args)
	{
		Test t=new Test();
		t.m1("ashvini");
		t.m1(new StringBuffer("ashvini"));	
	}

}

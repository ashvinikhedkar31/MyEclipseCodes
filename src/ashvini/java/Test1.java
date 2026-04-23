package ashvini.java;
class Animal  
{
	
}
class monkey1 extends Animal{
	
}

public class Test1 {
		public void m1(Animal  a)
		{
			System.out.println("Animal-version");
		}
		public void m1(monkey1 m)
		{
			System.out.println("monkey-version");
		}
		public static void main(String[]args)
		{
			Test1 t=new Test1();
			Animal a=new Animal();
			t.m1(a);
			monkey1 m=new monkey1();
			t.m1(m);
			Animal a1=new monkey1();
			t.m1(a1);
	    }
	}



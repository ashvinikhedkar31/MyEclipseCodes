package ashvini.java;
@FunctionalInterface

interface A123 {
	public abstract void m2(int a,int b);
	
    }
    class M{
    	public static void main(String[]args) {
    	A123 t=(a,b)-> System.out.println("sum="+ (a+b));
    
    	t.m2 (10,5);
    
    	}	
    }

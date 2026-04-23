package ashvini.java;
@FunctionalInterface
public interface ABC {
	
		public abstract void m1();
			
		}
		class H{
			public static void main(String[] args) {
				ABC a=()-> System.out.println("hello");
				a.m1();
			}
		}
	

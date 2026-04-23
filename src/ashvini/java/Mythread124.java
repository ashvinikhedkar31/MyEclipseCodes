package ashvini.java;
class AAA extends Thread{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		super.run();
		for (int i=1;i<=5;i++) {
			System.out.println("child thread ");
		}
	}
	}
	

public class Mythread124 {
	public static void main(String[] args) {
		AAA a=new AAA();
		a.start();
		for (int i=1;i<=5;i++) {
			System.out.println("main thread ");
		
		}
	}

}

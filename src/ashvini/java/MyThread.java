package ashvini.java;

class BBB implements Runnable{

	@Override
	public void run() {
		for (int i=0;i<5;i++) {
			System.out.println("child thread");
		}
	}
	}
	

public class MyThread {
	public static void main(String[] args) {
		BBB a=new BBB();
		Thread t=new Thread(a);
		t.start();
		for (int i=1;i<=5;i++) {
			System.out.println("main thread ");
		
		}
	}

}


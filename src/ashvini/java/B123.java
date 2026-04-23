package ashvini.java;


public class B123 {
	public static void main(String[] args) {
		Runnable d=()->{
			for (int i=0;i<=10;i++) {
				System.out.println("Ashvini");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		};
		Thread t=new Thread(d);
		t.start();
	}
}
	
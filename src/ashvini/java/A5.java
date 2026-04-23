package ashvini.java;

import java.util.Scanner;

public class A5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the table:");//using scanner class
		int n=sc.nextInt();
		
		
		Runnable d=()->{
			for (int i=1;i<=10;i++) {
				System.out.println(5*i);
				
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				//using scanner class put 5 as n
			}
		};
		Thread t=new Thread(d);
		t.start();
	}
}
	
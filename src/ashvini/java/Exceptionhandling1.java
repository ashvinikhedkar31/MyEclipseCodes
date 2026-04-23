//1 to 10 printing in one one second
//go into line no 11 there is a cross click on that chooses 1 st opetion and double click on that it give us 
//throws InterruptedException

package ashvini.java;

public class Exceptionhandling1 {
public static void main(String[] args) throws InterruptedException {
	for(int i=1;i<10;i++){
		System.out.println(i);
	}
	Thread.sleep(1000);
}}

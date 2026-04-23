package ashvini.java;

public class Palindrome {
	public static void main(String[] args) {
		int s=1222;
		int originals=s;
		int reverses=0;
		while(s!=0) {
			int a=s%10;
			reverses=reverses*10+s;
			s/=10;
		}
		if (originals==reverses)
		{
			System.out.println(originals+"is a palidrome number");
			
		}
		else
		{
			System.out.println(originals+"is not a palidrome number");
			
			
		}
		
	}
}

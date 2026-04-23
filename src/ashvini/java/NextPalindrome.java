package ashvini.java;

import java.util.Scanner;

public class NextPalindrome {
	public static void PrevPalindrome(int num) {
	int sum,rem = 0;
    int temp = 0;
    while(true) {
    	num-- ;
     temp=num ;
     rem=sum=0;
   
    {
    	 while (temp >0) {
        rem = temp % 10;
        sum=sum * 10+rem;
        temp = temp / 10;
    }
   if(sum==num){
	   System.out.println("Prev Palindrome " +num);
	   break;
   }}}
}


    public static void NextPalindrome(int num) {
        int sum,rem = 0;
        int temp = 0;
        while(true) {
        	num++ ;
         temp=num ;
         rem=sum=0;
       
        {
        	 while (temp >0) {
            rem = temp % 10;
            sum=sum * 10+rem;
            temp = temp / 10;
        }
       if(sum==num){
    	   System.out.println("Next Palindrome " +num);
    	   break;
       }}}
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
		NextPalindrome(num);
		PrevPalindrome(num);
		
    }
}
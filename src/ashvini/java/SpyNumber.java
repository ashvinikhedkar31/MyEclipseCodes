package ashvini.java;

import java.util.Scanner;

public class SpyNumber {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
      System.out.println("Enter number:");
      int num=sc.nextInt();
        int sum = 0;
        int pro =1 ;
        while(num!=0) {
        	int rem=num%10;
        	sum+=rem;
        	pro*=rem;
        	num/=10;
        }
        System.out.println(sum==pro?"spy":"not Spy");
    }
}
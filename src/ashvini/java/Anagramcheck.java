package ashvini.java;
import java.util.Arrays;
import java.util.Scanner;

public class Anagramcheck {
public static void checkAnagram(String s,String s2) {
	String s4=s.toLowerCase();
	String s3=s2.toLowerCase();
	
	if(s2.length() !=s3.length());{
	System.out.println("not anagram////");
	}
	{
		char[]s5=s2.toCharArray();
		char[]s6=s3.toCharArray();
		
		Arrays.sort(s5);
		Arrays.sort(s6);
		
		
	if (Arrays.equals(s5,s6)) {
		System.out.println("anagram String");
		
	}
	else {
		System.out.println("not anagram string");
	}
	
	
}}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s = sc.nextLine();

        System.out.print("Enter second string: ");
        String s1 = sc.nextLine();
        checkAnagram(s,s1);
    }}
       
    	
      
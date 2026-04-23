package ashvini.java;

public class UpperLowerString {
	    public static void main(String[] args) {
	        String s = "PRAtap";
	        int upper = 0;
	        int lower = 0;

	        for (int i = 0; i < s.length(); i++)
	        {
	            char ch = s.charAt(i);
	            if (ch>=65 && ch<=95) 
	            {
	                upper++;
	            } else
	            {
	                lower++;
	             }
	        }
	        System.out.println("Uppercase letters: " + upper);
	        System.out.println("Lowercase letters: " + lower);
	    }
	    }


package ashvini.java;

public class String10 {
	public static void main(String[] args) {
		String s="i am happy";
		int count=1;
		for(int i=0;i<s.length();i++) {
		if(s.charAt(i)==' '&&s.charAt(i+1)!=' ') {
			count++;
		}
		}
				
		System.out.println("word count:"+count);
	}

}

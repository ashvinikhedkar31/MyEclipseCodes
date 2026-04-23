package ashvini.java;

public class Duplication {
    
    public static void main(String[] args) {
        String str = "pratap";
        int[] count = new int[256];

        for (int i = 0; i < str.length(); i++) {
            count[str.charAt(i)]++;
        }

        System.out.println("Duplicate characters:");
        for (int i = 0; i < 256; i++) {
            if (count[i] > 1) {
                System.out.println((char)i + " : " + count[i]);
            }
        }
    }
}

package ashvini.java;

public class Test3 {
    public static void main(String[] args) {
        String s = "Ashvini";
        int[] a = new int[125];
        for (char ch : s.toCharArray()) {
            a[ch]++;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 1) {
                System.out.println((char) i + " " + a[i] + " time");
            }
        }
    }
}

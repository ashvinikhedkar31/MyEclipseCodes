package ashvini.java;
import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt(), 
        		arr[] = new int[size];
        for (int i = 0; i < size; i++) 
        	arr[i] = sc.nextInt();
        int max = arr[0],
        		
      second = Integer.MIN_VALUE;
        for (int i = 1; i < size; i++) {
            if (arr[i] > max) {
            	second = max;
            max = arr[i]; 
            }
            else if (arr[i] > second && arr[i] != max) 
            	second = arr[i];
        }
        System.out.println(second == Integer.MIN_VALUE ? "No second largest" : "Second largest: " + second);
    }
}

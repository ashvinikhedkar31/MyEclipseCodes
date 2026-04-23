package ashvini.java;

import java.util.Scanner;

public class DeleteElementFromArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size:");
        int size = sc.nextInt();

        int[] arr = new int[size + 1]; 
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Delete element:");
        int newElement = sc.nextInt();

        System.out.println("Enter index:");
        int index = sc.nextInt();
       
            System.out.println("Array after deleting element:");
            for (int i = size; i >index ; i--) {
                arr[i]=arr[i-1];
                
            } 
            arr[index]=newElement;
            
            for(int i=0;i<size;i++) {
            	System.out.println( arr[i] );
            }
            
        }
    }


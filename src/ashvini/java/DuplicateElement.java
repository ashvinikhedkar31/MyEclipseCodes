package ashvini.java;

import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateElement {
	public static void main(String[] args) {
		int[] arr = {1,2,2,3,3,4,4,5,5};
		Set<Integer>set=new LinkedHashSet<>();	
		
		for(int num:arr) {
			set.add(num);
		}
		System.out.println("Array after removing duplicates:");
		for(int num:set) {
			System.out.print(num + " ");
		
		
		}
		
	}	
	}
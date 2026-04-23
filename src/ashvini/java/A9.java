package ashvini.java;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class A9 {
	public static void main(String[] args) {
		List<Integer>L=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		Integer P=L.stream().min((a,b)->a.compareTo(b)).get();//min max program
	    System.out.println(P);
	}

}

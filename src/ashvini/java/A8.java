package ashvini.java;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class A8 {
	public static void main(String[] args) {
		List<Integer>List=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		List<Integer>P=List.stream().map(n->n*n).collect(Collectors.toList());
		System.out.println(P);
		}
}


package ashvini.java;

import java.util.Arrays;
import java.util.List;

public class A7 {
	public static void main(String[] args) {
	List<Integer>list=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
	list.stream().map(n->n*n).forEach(System.out::println);
	}}
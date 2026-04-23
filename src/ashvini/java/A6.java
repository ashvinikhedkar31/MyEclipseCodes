package ashvini.java;
import java.util.Arrays;
import java.util.List;

public class A6 {
	public static void main(String[] args) {
//		List<String>list=List.of("ash","addy","anika","rudy","Bhavya","shivay");//for name stardted with a
//		list.stream().filter(n->n.startsWith("a")).forEach(System.out::println);
		List<Integer>list=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		list.stream().filter(n->n%2==0).forEach(System.out::println);

		
	}

}

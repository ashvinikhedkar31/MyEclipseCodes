package ashvini.java;
import java.util.LinkedHashSet;
public class LinkedHashSet1 {
	public static void main(String[] args) {
		LinkedHashSet set = new LinkedHashSet();
		set.add("Apple");
        set.add("Banana");
        set.add("Orange");
        set.add(10);
        set.add(10);
        set.add(null);
        System.out.println(set);
		
	}

}

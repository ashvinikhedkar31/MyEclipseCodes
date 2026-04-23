//package ashvini.java;
//import java.util.TreeSet;
//public class TreeSet1 {
//	public static void main(String[] args) {
//		TreeSet num=new TreeSet();
//		num.add(5);
//		num.add(10);
//		num.add(30);
//		num.add(40);
//		num.add(50);
//		num.add(5);
//		
//		System.out.println(num);
//	}
//
//}

package ashvini.java;//reversed order program

import java.util.TreeSet;
import java.util.Comparator;
class MyComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Integer a=(Integer) o1;
		Integer b=(Integer) o2;
		return -a.compareTo(b);
	}
}

public class TreeSet1 {
    public static void main(String[] args) {
        TreeSet<Integer> r = new TreeSet(new MyComparator());

        r.add(5);
        r.add(10);
        r.add(30);
        r.add(40);
        r.add(50);
        r.add(5);

        System.out.println("Reversed Treeset:"+r); 
    }
}

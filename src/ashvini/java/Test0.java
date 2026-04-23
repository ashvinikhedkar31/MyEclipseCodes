//ststic method

package ashvini.java;

public class Test0 {
	void display() {
		System.out.println(1);
	}
	static void show() {
		System.out.println(2);
	}
	public static void main(String[] args) {
	Test0 t=new Test0();
	t.display();
	Test0.show();	//class directly with class name
	}

}

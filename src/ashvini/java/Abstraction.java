package ashvini.java;
abstract  class car{
	public abstract void fuletype();
	public void colourtype(){
		System.out.println("white");
	}
	
}
class Tata extends car{
	public void fuletype() {
		System.out.println("cng");
	}
}

public class Abstraction {
	public static void main(String[] args) {
		Tata t=new Tata();
		t.fuletype();
		t.colourtype();
	}

}

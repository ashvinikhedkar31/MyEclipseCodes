package ashvini.java;
public class Test5 {
    int rollnum;
    String name;
    static String collegename;

    
    public Test5(int rollnum, String name) {
		super();
		this.rollnum = rollnum;
		this.name = name;
	}


	public Test5(int rollnum, String name, String collegename) {
        this.rollnum = rollnum;
        this.name = name;
        Test5.collegename = collegename; 
    }

    
    public String toString() {
        return "Roll Number: " + rollnum + ", Name: " + name + ", College Name: " + collegename;
    }

  
    public static void main(String[] args) {
        Test5 t = new Test5(100, "ashvini", "ABC College");
        System.out.println(t); 
    }
}

package ashvini.java;

public class Employee {
	int empid;
	String name;
	static String company="Ingecno";
	public Employee(int empid, String name) {
		super();
		this.empid = empid;
		this.name = name;
	}
	void display() {
		System.out.println(empid+""+name+""+company);
	}
	public static void main(String[] args) {
		Employee e=new Employee(101,"Ashvini");
		e.display();
	}

}

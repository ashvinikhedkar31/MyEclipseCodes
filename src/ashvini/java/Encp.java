package ashvini.java;

public class Encp {
	 private int RollNum;
	 private String Name;
	 private String College;

	 public int getRollnum() {
		return RollNum;
	 }

	 public void setRollnum(int rollnum) {
		this.RollNum = rollnum;
	 }

	 public String getName() {
		return Name;
	 }

	 public void setName(String name) {
		this.Name =name;
	 }

	 public String getCollege() {
		return College;
	 }

	 public void setCollege(String College) {
		this.College = College;
	 }


	class Test5{
		public static void main(String[] args) {
			Encp e1=new Encp();
			e1.setRollnum(120);
			System.out.println(e1.getRollnum());
			e1.setName("Ashvini");
			System.out.println(e1.getName());
			e1.setCollege("keystone school of engineering");
			System.out.println(e1.getCollege());
		}  
		
	}
	}


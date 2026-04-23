package ashvini.java;

import java.util.Scanner; 
interface A
{
    void input();
    void output();
}

class B implements A {
    String name;
    int salary;
    public void input()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter salary: ");
        salary = sc.nextInt();
    }
    public void output()
    
    {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class Interface {
    public static void main(String[] args) 
    {
        B a = new B();
        a.input();
        a.output();
    }
}

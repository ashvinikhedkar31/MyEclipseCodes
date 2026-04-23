package ashvini.java;
class Property {
    public void property() {
        System.out.println("cash + gold + land");
    }

    public void marry() {
        System.out.println("Aishwarya + Priyanka");
    }
}

class Remarry extends Property {
    public void marry() {
        System.out.println("Katrina");
    }
}

public class Test6 {
    public static void main(String[] args) {
        Property p = new Property();
        p.marry(); 
        Remarry rm = new Remarry();
        rm.marry(); 

        Property p2 = new Remarry(); 
        p2.marry(); 
    }
}

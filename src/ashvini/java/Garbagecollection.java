package ashvini.java;

	public class Garbagecollection {
	    public static void main(String[] args) {
	    	Garbagecollection obj1=new Garbagecollection();
	    	Garbagecollection obj2=new Garbagecollection();

	        obj1 = null;
	        obj2 = null;

	        System.gc();
	    }

		@Override
		protected void finalize() throws Throwable {
			// TODO Auto-generated method stub
			System.out.println("collect garbage like radhika");
			super.finalize();
		}
	}







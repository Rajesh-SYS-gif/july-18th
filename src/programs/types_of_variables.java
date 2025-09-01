package programs;

public class types_of_variables {
	 public void display() {
	        int localVar = 10; // Local variable
	        System.out.println(localVar);
	    }
	 int instanceVar = 20; // Instance variable

	    public void display1() {
	        System.out.println(instanceVar);
	    }
	    static int staticVar = 30; // Static variable

	    
	       
	    

	 public static void main(String[] args) {
		types_of_variables t=new types_of_variables();
		t.display();
		t.display1();
		 System.out.println(types_of_variables.staticVar);
	}
}

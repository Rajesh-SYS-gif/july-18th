package programs;

public class constructor {
	  int num;
	    String name;

	    // Constructor
	    constructor(int n, String nm) {
	        num = n;
	        name = nm;
	    }

	    void display() {
	        System.out.println(num + " - " + name);
	    }
	

	
	    public static void main(String[] args) {
	        // Object create → constructor call ஆகும்
	        constructor obj = new constructor(101, "Rajesh");
	        obj.display();
	    }

}

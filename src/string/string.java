package string;

public class string {
	public static void main(String[] args) {
		 String s="java";
		 String s1="java";
			 
		 System.out.println(System.identityHashCode(s));
		 System.out.println(System.identityHashCode(s1));  
		 
		 String t=new String("java");
		 String t1=new String("java");
		 System.out.println(System.identityHashCode(t));
		 System.out.println(System.identityHashCode(t1));  
			 
	      }
	 
	}



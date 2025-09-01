package programs;

import java.io.File;

public class filehandling {
	public static void main(String[] args) {
		File f=new File("C:\\Users\\rajes\\eclipse-workspace\\July_18th\\NewFolder");
			boolean mkdire = f.mkdir();
			System.out.println(mkdire);
			
		
	}

}

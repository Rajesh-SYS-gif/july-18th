package programs;

import java.util.*;

public class program {
	public static void main(String[] args) {
		List d=new ArrayList<>();
		d.add(10);
		d.add(10);
		d.add(78);
		System.out.println(d.size());
		d.add(2,100);
		System.out.println(d);
		d.add(89);
		System.out.println(d);
	}

}

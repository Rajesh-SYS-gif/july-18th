package programs;

import java.util.Arrays;

public class arrays {
	public static void main(String[] args) {
		
		int a[]= {10,20,30};
		//System.out.println(a.length);
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		int b[]=new int[10];
		b[0]=40;
		b[1]=30;
		b[2]=50;
		b[3]=45;
		b[4]=45;
		b[5]=44;
		b[6]=43;
		b[7]=43;
		System.out.println(a[2]);
		Arrays.sort(b);
//		for(int i=0;i<b.length;i++)
//				{
//			System.out.println(b[i]);
//				}
            for(int x:b)
            {
            	System.out.println(x);
            }

	}

}

package non_acess_modifier;

public class non_acess_modifier {
	int a=1000;
	public void studentInfo() {
	//	int a=10;
		System.out.println(a);
	}
	public void studentInfo1() {
		int b=100;
		System.out.println(b);
	}
	public static void main(String[] args) {
		non_acess_modifier a=new non_acess_modifier();
		a.studentInfo();
		a.studentInfo1();
	}

}

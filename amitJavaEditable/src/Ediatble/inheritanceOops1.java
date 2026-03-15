package Ediatble;

class A10{
	
	int x= 10;
	int y = 20;
	void m1() {
		System.out.println(x + "...."+ y);
	}
	
}

class B10 extends A10{
	
	int x= 30;
	int y = 40;
	void m2() {
		System.out.println(x + "...."+ y);
		System.out.println(super.x + "...."+ super.y);
	}
	
	void m3() {
		x = 50;
		y= 40;
		
		super.x=70;
		super.y=80;
	}
	
}


public class inheritanceOops1 {

	public static void main(String[] args) {
		B10 b1 = new B10();
		A10 a1 = b1;
		
		B10 b2 = new B10();
		A10 a2 = b2;
		
		b1.m3();
		
		System.out.println(b1.x + "..."+ b1.y); // 50 40
		System.out.println(a1.x + "..." + a1.y); // 70 80
		
		System.out.println(b2.x + "..." + b2.y); // 50 40
		System.out.println(a2.x + "..." + a2.y);// 
		
		b1.m1();
		b2.m1();
		b1.m2();
		b2.m2();
		

	}

}

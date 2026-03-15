package Ediatble;

class A{
	static int x = m1();
	static int m1() {
		System.out.println("A");
		x=50;
		return 60;
	}
}
class B extends A{
	//int x = m1();
	static int x ;
	static int m1() {
		System.out.println("B");
		x = 70;
		return 80;
	}

}
public class Edit {
	public static void main(String[] args) {
		B b = new B();
      A  a= b;
      
      System.out.println("x =" + b.x);
      System.out.println("x =" + a.x);

	}
}

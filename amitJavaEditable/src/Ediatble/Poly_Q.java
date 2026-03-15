package Ediatble;

class A1{
	void m1(float f){
		System.out.println("A float-arg");
	}
}
class B1 extends A1{
	void m1(int i) {
		System.out.println("B int-arg");
	}
}
public class Poly_Q {
	public static void main(String[] args) {
		B1 b = new B1();
		b.m1(50);
		b.m1('c');
		b.m1(50L);
		
		A1 a = new B1();
		a.m1(50);
		a.m1('c');
		a.m1(50L);
	}
}

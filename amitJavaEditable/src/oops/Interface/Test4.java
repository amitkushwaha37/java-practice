package oops.Interface;

interface Example4{
	int a = 10;
	
	void m1();
	
	class A{}
	
	default void m2() {}
	static void m3() {}
	
	private static void m4() {}
	private void m5() {}
	
	public static void main(String[] args) {
		System.out.println("interface is executed");
	}
	
	static int i1 = 10;
	int i2 = 20;
	//static {}
	//{}
	//Example(){}
	
	//private abstract void m6();
	
	abstract void m7();
	//protected abstract void m8();
	public abstract void m9();
	
	//private default void m10() {}
	//protected default void m10() {}
	
	int x;
}

class Test08

public class Test4 {

	public static void main(String[] args) {
		

	}

}

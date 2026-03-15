package oops;

class example1{
	static void m1() {                 // method hiding
		System.out.println("example1 m1");
	}
	
	void m2() {
		System.out.println("example1 m2");     //mor
	}
	
	int m3(String s) {
		System.out.println("example1 m3" + s);
		return 50;
	}
	
	static void m3() {
		System.out.println("example1 m3");
	}
	
	
}

class Sample1 extends example1{
	static void m1() {                 // method hiding
		System.out.println("Sample1 m1");
	}
	
	void m2() {
		System.out.println("Sample1 m2");     //mor
	}
	
	void m3(float f, int x) {
		System.out.println("float * int" );  
	}
}


public class polymorphism2 {

	public static void main(String[] args) {
		
		example1 e = new Sample1();
		e.m1();   // parent
		e.m2();   // sample
		e.m3();    // 
		e.m3("50");
		//e.m3(4.4f,4);
		
		System.out.println("==================");
		
		Sample1 s = new Sample1();
		s.m1();
		s.m2();
		s.m3();
		s.m3(4.2f,6);
		
		
	}

}



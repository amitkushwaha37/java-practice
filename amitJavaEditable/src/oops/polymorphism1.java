package oops;

 class Example {

	static void m1() {                        //compile time
		System.out.println("Example m1");
	}
	
	void m2() {
		System.out.println("Example m2");    //run time
	}
	
	void m3() {
		System.out.println("Example m3");     // run time
	}
	
	void m4() {
		System.out.println("Example m4");     // run time
	}

}


class Sample extends Example{
	
	static void m1() {
		System.out.println("Sample m1");
	}
	
	void m2() {
		System.out.println("Sample m2");
	}
	void m4(String s) {
	System.out.println("Sample m3(int-param)" + s);
	}

}
class polymorphism1 {
public static void main (String [] args) {
	
	Sample s=new Sample();
	s.m1();
	s.m2();
	s.m3();
	s.m4();
	s.m4("hk");
	System.out.println("================");
	Example e = new Example();
	e.m1();
	e.m2();
	e.m3();
	e.m4();
//	e.m4("hk");
	
	System.out.println("====================");
	
	Example e1 = new Sample();
	e1.m1();   // parent call method hiding
	e1.m2();   // child call MOR
	e1.m3();   // parent cal  mor
	e1.m4();      //parent call
	//e1.m4("hk");
	
}

}

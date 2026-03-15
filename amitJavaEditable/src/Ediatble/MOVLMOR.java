package Ediatble;

class Example{
	void add(int a, int b) {
		System.out.println(" Example int, int");
	}
	void add(String a, Float b) {
		System.out.println("Example String, Float");
	}
	int add(String s1, String s2) {
		System.out.println("Example String, String");
		return 10;
	}
}

class Sample extends Example {
	void add(int x, int y) {
		System.out.println("Sample int, int");
	}
	Float add(Float a, int b) {
		System.out.println("Sample Float, int");
		return a + b;
	}
	String add(String s1, Double d) {
		System.out.println("Sample String, Double");
		return s1 + d;
	}
}

public class MOVLMOR {

	public static void main(String[] args) {
		Sample s =new Sample();
		s.add(10, 20);
		//s.add("abc", 20);
		s.add("abc", "xyz");
		s.add("10", 20.0);
		//s.add(10, 20.0f);
		System.out.println("===============================");
		
		Example e = new Sample();
		e.add(10, 20);
	//	e.add("abc", 20);
		e.add("abc", "xyz");
		//e.add("10", 20.0);
		//e.add(10, 20.0f);
		

	}

}

package Revision_19122025.loop;

interface Sam{
	void add(int a, int b);
	
	default void joker() {
		System.out.println("default Method");
		helper();
	}
	
	static int test(int a, int b) {
		//System.out.println("Static Sum =" + (a+b));
		return a+b;
	}
	
	private void helper() {
		System.out.println("Hii to helper method");
	}
	
	String toString();
}


class SamImpl implements Sam{

	@Override
	public void add(int a, int b) {
		System.out.println("multiply =" +(a * b));
	}	
	
	@Override
	public void joker() {
		Sam.super.joker();
		System.out.println("sub joker");
	}
}

public class Functional {

	public static void main(String[] args) {
		Sam s = new Sam() {

			@Override
			public void add(int a, int b) {
				System.out.println("sum = " + (a+b));
				
			}
			
			@Override
			public String toString() {
				return "Anonymous String";
			}
		};
		s.add(10, 20);
		System.out.println(s.toString());
		
		Sam sa = (a,b)->{
			System.out.println(a + b);
		};
		sa.add(30, 40);
		s.joker();
		sa.joker();
		int a=Sam.test(5, 6);
		System.out.println("static return ="+ a);
		
		Sam sc = new SamImpl();
		sc.add(30, 5);
		sc.joker();
		
	}

}

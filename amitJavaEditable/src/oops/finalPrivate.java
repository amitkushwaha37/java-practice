package oops;

class final1 {
	     final  void m12(){
	    	 System.out.println("final parent");
	     }
	
	private void m22() {
		System.out.println("private final");
	}
}

class b extends final1{
	void m3() {
		m12();
	}
}


public class finalPrivate {

	public static void main(String[] args) {
		final1 f = new  final1();
		f.m12();
		//f.m22();   private so cannot call
		
		System.out.println("=====================");
		
		b b1 = new b();
			b1.m3();
			b1.m12();
		

	}

}

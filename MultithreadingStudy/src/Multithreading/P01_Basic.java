package Multithreading;

public class P01_Basic  {

	public static void main(String[] args) {
		
		P02_Basic p2 = new P02_Basic();
	//	p2.start();    for extend thread
		Thread t1 = new Thread(p2);
		t1.start();
		
		for( ; ; ) {
			System.out.println("Hello");
		}
			//System.out.println(Thread.currentThread().getName());
	}

}

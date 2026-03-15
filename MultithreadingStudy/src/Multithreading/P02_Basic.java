package Multithreading;

//public class P02_Basic extends  Thread {
	public class P02_Basic implements  Runnable {

	@Override 
	public void run() {
		for(;;) {
			System.out.println("world"); 
		}
	}

	
	

}

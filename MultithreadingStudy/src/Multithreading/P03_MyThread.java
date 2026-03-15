package Multithreading;

public class P03_MyThread extends Thread {

	@Override
	public void run() {
		
		System.out.println("RUNNING");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}

	public static void main(String[] args) throws InterruptedException {
		
		P03_MyThread p1 = new P03_MyThread();
		System.out.println(p1.getState());   //NEW
		p1.start();
		System.out.println(p1.getState());
		Thread.sleep(200);
		System.out.println(p1.getState());
		p1.join(); //make one thread wait for another thread to finish before continuing execution.
		System.out.println(p1.getState());
		
		
	}

}

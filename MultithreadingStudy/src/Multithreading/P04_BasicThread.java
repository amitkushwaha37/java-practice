package Multithreading;

public class P04_BasicThread extends Thread {

	@Override
	public void run() {
		System.out.println("Thread is running");
		for(int i =0 ; i<=5; i++) {
		try {
			Thread.sleep(2000);
		}
		catch( Exception e) {
			e.printStackTrace();
		}
		System.out.println("completed 2 second = " + i);
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		P04_BasicThread p4 = new P04_BasicThread();
		p4.start();
		p4.join();
		System.out.println("waiting");

	}

}

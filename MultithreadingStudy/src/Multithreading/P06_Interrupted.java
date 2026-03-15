package Multithreading;

public class P06_Interrupted extends Thread {

		@Override
		public void run() {
			try {
				Thread.sleep(2000);
				System.out.println("Thread is running");
			} catch (InterruptedException e) {
				System.out.println("Interrupted = " + e);
				
				
			}
		}
	
	public static void main(String[] args) {
		P06_Interrupted p06 = new P06_Interrupted();
		p06.start();
		p06.interrupt();

	}

}

package Multithreading;

public class P07_Yield extends Thread {

	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName() + "is running");
			Thread.yield(); //It causes the current thread to temporarily pause and give a chance to other threads of the same priority.
		}
	}
	
	public static void main(String[] args) {
		P07_Yield p07 = new P07_Yield();
		P07_Yield p007 = new P07_Yield();
		p07.start();
		p007.start();

	}

}

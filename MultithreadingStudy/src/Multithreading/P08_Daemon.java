package Multithreading;

public class P08_Daemon extends Thread {


	@Override
	public void run() {
		while(true) {
			System.out.println("Hello World");
		}
	}

	public static void main(String[] args) {
		P08_Daemon p8 = new P08_Daemon();
		p8.setDaemon(true);//A daemon thread is a background thread that runs behind the scenes to support other threads.
//Examples: garbage collector, monitoring threads, log cleanup threads.
		//Must be called before start()
//If you call setDaemon(true) after start(), Java throws an exception:
		p8.start();
		System.out.println("Main Done");

	}

}

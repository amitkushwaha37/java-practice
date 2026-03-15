package MultiThreading;

class MyRunnable implements Runnable{
	
	public void run() {
		System.out.println("Thread is running");
	}
	
}

public class implement1 {

	public static void main(String[] args) {
System.out.println("Main start");
		MyRunnable mr = new MyRunnable();
		Thread mt1 = new Thread(mr);
		mt1.start();
		System.out.println("Main stop");
	}

}

package Learning_Multithreading;

//With Synchronization

class Counter{
	int count = 0;
	
    // Synchronized method to prevent race condition
	public synchronized void increment() {
		
		
		
		
		
		count++;
	}
	
}

public class P05_RaceConditionExample_1{
	public static void main(String[] args) {
		Counter counter = new Counter();
		
		Runnable runnable = () -> {
			for(int i = 0; i<100; i++) {
				counter.increment();
			}
		};
		
		Thread thread = new Thread(runnable);
		Thread thread2 = new Thread(runnable);
		Thread thread3 = new Thread(runnable);
		
		thread.start();
		thread2.start();
		thread3.start();
		
		// Ensure main thread waits for all threads to complete
		try {
		    thread.join();
		    thread2.join();
		    thread3.join();
		} catch (InterruptedException e) {
		    e.printStackTrace();
		}

		System.out.println(counter.count);
	}
}

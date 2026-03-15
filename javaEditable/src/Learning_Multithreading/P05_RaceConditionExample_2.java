package Learning_Multithreading;

//Without Synchronization

class Counter2{
	
	private int count = 0;
	
	public void increment() {
		count++;
	}
	
	public int getCount() {
		return count;
	}
}

public class P05_RaceConditionExample_2 {
	public static void main(String[] args) throws InterruptedException {
		
		Counter2 counter = new Counter2();
		
		Runnable runnable = () -> {
			for(int i = 0; i < 1000; i++) {
				counter.increment();;
			}
		};
		
		Thread thread = new Thread(runnable);
		Thread thread2 = new Thread(runnable);
		Thread thread3 = new Thread(runnable);
		
		thread.start();
		thread2.start();
		thread3.start();
		
		thread.join();
		thread2.join();
		thread3.join();
		
		System.out.println(counter.getCount());

	}
}

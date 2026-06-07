package MultiThreading.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServices {

	
	public static void main(String[] args) {
		
		ExecutorService executor = Executors.newFixedThreadPool(3);
		
		for (int i = 1; i <=10; i++) {
			int taskid=i;
			executor.submit(() -> {
				System.out.println("Execeutor " +  taskid + " " + Thread.currentThread().getName() );
			});
		}
		executor.shutdown();
		System.out.println("going to shutdown");
	}
}

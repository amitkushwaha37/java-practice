package Multithreading.executorFramework;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class exeFrame {

	public static void main(String[] args) {
		long startTime = System.currentTimeMillis();
		ExecutorService executorService=Executors.newFixedThreadPool(9);//child
	//	Executor executorService=Executors.newFixedThreadPool(9);  // parent
		for(int i=1; i<10;i++) {
			int finalI = i;
		Future<?> future=executorService.submit(() -> {       // in ExecutorService
			//	executorService.execute(() -> { // in Executor
				long result =factorial(finalI);
				System.out.println(result);
				
			});
			
		}
			executorService.shutdown();  // not use while Executor
			//start hote he sysout phele print hota tha but awaittermination blocked krke rakta hai jb tak all task execute ni ho jata 
//			try {
//				executorService.awaitTermination(100, TimeUnit.SECONDS);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
		System.out.println("Total time :- "+ (System.currentTimeMillis() - startTime));
	}
	
	public static long factorial(int n) {
	  try {
		Thread.sleep(1000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		throw new RuntimeException();
	}
		long result =1;
		for (int i = 1; i <= n; i++) {
			result *= i;
		}
		return result;
	}

}

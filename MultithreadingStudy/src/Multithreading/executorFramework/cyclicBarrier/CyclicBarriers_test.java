package Multithreading.executorFramework.cyclicBarrier;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


public class CyclicBarriers_test {

	public static void main(String[] args) {
		
		
			
			int numberOfServices = 3;
			ExecutorService executorService =Executors.newFixedThreadPool(numberOfServices);
			CyclicBarrier barrier = new CyclicBarrier(numberOfServices);
			executorService.submit(new DependentService(barrier));
			executorService.submit(new DependentService(barrier));
			executorService.submit(new DependentService(barrier));
		
			
			System.out.println("Main");
			executorService.shutdown();
			
			

		}

	}

class DependentService implements Callable<String>{
	
	private final CyclicBarrier barrier; 
	
	

public DependentService (CyclicBarrier barrier2) {
	 this.barrier = barrier2;
	}

 

	@Override
	public String call() throws Exception {

		System.out.println(Thread.currentThread().getName()+" service Started");
		Thread.sleep(1000);
		System.out.println(Thread.currentThread().getName() + " is waiting at the barrier");
		barrier.await();
		return "ok";
		
	}

}


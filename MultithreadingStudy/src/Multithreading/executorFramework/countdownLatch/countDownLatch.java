package Multithreading.executorFramework.countdownLatch;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
//using executors and callable
public class countDownLatch {

	public static void main(String[] args) throws InterruptedException {
		
		int numberOfService = 3;
		ExecutorService executorService =Executors.newFixedThreadPool(numberOfService);
		CountDownLatch latch = new CountDownLatch(numberOfService);
		executorService.submit(new DependentService(latch));
		executorService.submit(new DependentService(latch));
		executorService.submit(new DependentService(latch));
	//	latch.await();
		latch.await(5, TimeUnit.SECONDS);
		
		System.out.println("Main");
		executorService.shutdown();
		
		

	}

}

class DependentService implements Callable<String>{
	
	private final CountDownLatch latch; 
	
	

public DependentService (CountDownLatch latch) {
	 this.latch = latch;
	}

 

	@Override
	public String call() throws Exception {

		try {
		//	Thread.sleep(2000);
				Thread.sleep(6000);
				System.out.println(Thread.currentThread().getName() + " service started");
		} finally {
			latch.countDown();
		}
		return "ok";
	}

}

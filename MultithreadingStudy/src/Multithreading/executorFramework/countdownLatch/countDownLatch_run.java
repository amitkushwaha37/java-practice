package Multithreading.executorFramework.countdownLatch;

import java.util.concurrent.CountDownLatch;

public class countDownLatch_run {

	public static void main(String[] args) throws InterruptedException {
		
		int numberOfServices = 3;
		CountDownLatch latch = new CountDownLatch(numberOfServices);
		for(int i=0; i< numberOfServices; i++) {
			new Thread(new DependentServices(latch)).start();
		}
		latch.await();
		System.out.println("Main");

	}

}

class DependentServices implements Runnable{

	private final CountDownLatch latch;
	
	
	public DependentServices(CountDownLatch latch) {
		this.latch=latch;
	}
	
	@Override
	public void run() {
			try {
				System.out.println(Thread.currentThread().getName() + " service started");
				Thread.sleep(2000);
			}catch(Exception e) {
				e.printStackTrace();
			}finally {
				latch.countDown();
			}
	}
	
}

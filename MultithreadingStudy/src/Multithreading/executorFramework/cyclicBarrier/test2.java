package Multithreading.executorFramework.cyclicBarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class test2 {

	public static void main(String[] args) {
		int numberOfSubsSystem= 4;
		CyclicBarrier barrier = new CyclicBarrier(numberOfSubsSystem, new Runnable() {
			
			@Override
			public void run() {
				System.out.println("All system are up and running. system startup complete");
				
			}
		});
		
		Thread webServerThread = new Thread(new SubSystem("Web Server", 2000, barrier));
		Thread databaseThread = new Thread(new SubSystem("Database Thread", 4000, barrier));
		Thread cacheThread = new Thread(new SubSystem("cache thread", 3000, barrier));
		Thread messagingServiceThread = new Thread(new SubSystem("messaging Service Thread", 3500, barrier));
		
		webServerThread.start();
		databaseThread.start();
		cacheThread.start();
		messagingServiceThread.start();

	}

}


class SubSystem implements Runnable{
	
	private String name;
	private int initialization;
	private CyclicBarrier barrier;
	
	public SubSystem(String name, int initialization, CyclicBarrier barrier) {
		this.name=name;
		this.initialization= initialization;
		this.barrier= barrier;
	}
	
	

	@Override
	public void run() {
		try {
			System.out.println(name + " initialization started");
			Thread.sleep(initialization);
			System.out.println(name + " initialization completed");
			barrier.await();
		}catch(InterruptedException | BrokenBarrierException  e) {
			e.printStackTrace();
			
		}
		
	}
	
}

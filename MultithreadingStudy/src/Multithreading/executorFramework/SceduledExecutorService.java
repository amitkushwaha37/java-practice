package Multithreading.executorFramework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class SceduledExecutorService {

	public static void main(String[] args) {
		
		ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);
		
//	 		5, TimeUnit.SECONDS);
		scheduledExecutorService.scheduleAtFixedRate(() -> System.out.println("Task executed after every  5 sec delay ! "), 
				5,5, TimeUnit.SECONDS);
		
		//	scheduledExecutorService.scheduleWithFixedDelay(null, 0, 0, null)
		ScheduledFuture<?> scheduledFuture = scheduler.
		l
		
		scheduledExecutorService.schedule(() -> {System.out.println("ShutDown!!!!");
		scheduledExecutorService.shutdown();
		},20,TimeUnit.SECONDS);
		scheduledExecutorService.shutdown();
		
	}

}

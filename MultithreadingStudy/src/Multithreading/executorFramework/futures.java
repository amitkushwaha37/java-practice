package Multithreading.executorFramework;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class futures {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		ExecutorService executorService = Executors.newSingleThreadExecutor();
		
	//	Callable<String> callable = () -> "hello"; 
		Future<?> future = executorService.submit(() -> System.out.println("hello"));
		
		future.get();
		executorService.shutdown();
		System.out.println(executorService.isTerminated());
	//	Future<String> submit = executorService.submit(() -> System.out.println("Hello"), "SUCCESS");

	
	}

}

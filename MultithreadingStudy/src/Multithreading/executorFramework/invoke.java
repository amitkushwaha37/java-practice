package Multithreading.executorFramework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class invoke {

	public static void main(String[] args)  {
		
		ExecutorService executorService = Executors.newFixedThreadPool(2);
		
		Callable callable1 = () -> {
			Thread.sleep(1000);
			System.out.println("Task 1");
			return 1;
		};
		Callable callable2 = () -> {
			Thread.sleep(1000);
			System.out.println("Task 2");
			return 2;
		};
		Callable callable3 = () -> {
			Thread.sleep(1000);
			System.out.println("Task 3");
			return 3;
		};
		
		List<Callable<Integer>> list = Arrays.asList(callable1,callable2,callable3);
		
		//List<Future<Integer>> futures = executorService.invokeAll(list);
		List<Future<Integer>> futures = null;
		try {
			futures = executorService.invokeAll(list,1,TimeUnit.SECONDS);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			Integer i = executorService.invokeAny(list);
			System.out.println(i);
		} catch (InterruptedException | ExecutionException e) {
			
			e.printStackTrace();
		}
		for (Future<Integer> f : futures) {
			try {
				System.out.println(f.get());
			} catch (InterruptedException | ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		executorService.shutdown();
		System.out.println("hello world");
	}
	
	

}

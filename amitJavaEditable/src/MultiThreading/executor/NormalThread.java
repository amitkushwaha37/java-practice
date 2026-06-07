package MultiThreading.executor;

public class NormalThread {

	public static void main(String[] args) {
		
		for(int i = 1 ; i<=10;i++) {
			int taskid= i;
			
			Thread thread = new Thread(() -> {
				System.out.println("executor task " + taskid + 
						" by " + Thread.currentThread().getName());
			});
			thread.start();
		}

	}

}

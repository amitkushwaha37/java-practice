package MultiThreading;

class Print1too20 implements Runnable{
	
	public void run() {
		System.out.println("Thread is running");
		for(int i = 1; i<=20; i++) {
			System.out.println("run i = "+ i);
		}
	}
}


public class Print1to20ThreadImplement {

	public static void main(String[] args) {
		System.out.println("Main Start");
		
		Print1to20 pt1= new Print1to20();
		Thread th = new Thread(pt1);
		th.start();
		
		for(int i = 20 ; i>=1; i--) {
			System.out.println("main i = "+ i);
		}
		System.out.println("Main Stop");
		
//		Thread thread = new Thread(() -> {
//		for(int i = 0; i < 10; i++) {
//			System.out.println(i);
//		}});
//		
//		Thread thread2 = new Thread(() -> {
//			for(int i = 0; i < 10; i++) {
//				System.out.println(i);
//			}});
		
//		thread.start();
		//thread2.start();
	}

}

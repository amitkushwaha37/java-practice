package MultiThreading;

class MyThreads13 extends Thread{
	
	@Override
	public void run() {
		for (int i = 1; i <=20; i++) {
			System.out.println("run i =" + i);
		}
	}
}



public class Test13_ThreadPriority {

	public static void main(String[] args) {
   
		MyThreads13 mt1 = new MyThreads13();
		MyThreads13 mt2 = new MyThreads13();
		
		System.out.println("mt1 priority: " + mt1.getPriority());  // beacuse custom thread default priority is 5.
		System.out.println("mt2 priority: " + mt2.getPriority()); 
		
		mt1.setPriority(9);   // priority is from 1 to 10
		mt2.setPriority(7);
		//mt1.setPriority(-3);
		//mt2.setPriority(12);
		
		System.out.println("\nmt1 priority: " + mt1.getPriority());
		System.out.println("mt2 priority: " + mt2.getPriority());
		
		mt1.start();
		mt2.start();
		
		System.out.println("main end");
	}

}

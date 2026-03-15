package MultiThreading;

class MyThread10 extends Thread{
	@Override
	public void run() {
		System.out.println("run start");
		System.out.println("main #3 ="+ getState());
		try {
		Thread.sleep(100);
		}
		catch(InterruptedException e){
			e.printStackTrace();
		}
		System.out.println("run end");
	}
}



public class Test10_LifeCycleThread  {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("main start");
		
		MyThread10 mt = new MyThread10();
		System.out.println("main #1 ="+ mt.getState());
		mt.start();
		
		System.out.println("main #2 ="+ mt.getState());
		Thread.sleep(50);
		System.out.println("main #4 ="+ mt.getState());
		
		Thread.sleep(150);
		System.out.println("main #5 ="+ mt.getState());
		
		
		System.out.println("main end");
		
		
	}

}

package MultiThreading;

class MyThreads12 extends Thread{
	
	@Override
	public void run() {
		for (int i = 1; i <=20; i++) {
			System.out.println("run i =" + i);
		}
	}
}



public class Test12_ThreadScheduling {

	public static void main(String[] args) {
   
		MyThreads12 mt = new MyThreads12();
		mt.start();
		
		for (int i = 1; i <=20; i++) {
			System.out.println("main i =" + i);
		}
	}

}

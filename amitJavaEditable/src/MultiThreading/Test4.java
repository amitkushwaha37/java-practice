package MultiThreading;


class Thread3 extends Thread{
	public void run() {
		for(int i= 20; i>=1; i--) {
			System.out.println("Run :" + i);
		}
	}
}



public class Test4 {

	public static void main(String[] args) {
		 System.out.println("main start");
		Thread3 t = new Thread3();
		   t.start();            //custom thread will work
		   t.start();    //exception  IllegalThreadStateException
		   for(int i = 20 ; i>=1; i--) {
				System.out.println("main i = "+ i);
			}
		     System.out.println("\nmain stop");
		 
		        
		        
				
	}

}

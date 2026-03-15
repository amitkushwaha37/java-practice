package MultiThreading;

class Thread4 extends Thread{
	public void run() {
		for(int i= 20; i>=1; i--) {
			System.out.println( getName()+" Run :" + i);
		}
	}
}



public class Test5_MultipleCT {

	public static void main(String[] args) {
		Thread4 t = new Thread4();
		t.start();     //-> JVM ,  t.start , getName , Thread-0
		
		Thread4 t1 = new Thread4();
		t1.start();   //-> JVM ,  t1.start , getName , Thread-1
	
	}

}

package MultiTasking;


//     There are two ways to achieve multithreading 
//       1.By Extending Thread class.

public class P02_Achieving_Multitasking extends Thread {
	public void run() {
		for (int i = 1; i <=5; i++) {
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		P02_Achieving_Multitasking ref1 = new P02_Achieving_Multitasking();
		P02_Achieving_Multitasking ref2 = new P02_Achieving_Multitasking();
		
		ref1.start();
		ref2.start();

	}
}

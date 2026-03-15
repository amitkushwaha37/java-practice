package Learning_Multithreading;


class NumberPrinter{
	private int number = 1;
	private final int limit;
	
	NumberPrinter(int limit){
		this.limit = limit;
	}
	
	public synchronized void printOdd() {
		while(number <= limit) {
			if(number % 2 != 0) {
				try {
					wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.out.println("Even: " + number++);
			notify();
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public synchronized void printEven() {
		while(number <= limit) {
			if(number % 2 == 0) {
				try {
					wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.out.println("Odd: " + number++);
			notify();
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
public class P04_Even_Odd_Synchronization {
	public static void main(String[] args) {
		NumberPrinter numberPrinter = new NumberPrinter(20);
		
		Runnable runnable = () -> numberPrinter.printOdd();
		Runnable runnable2 = () -> numberPrinter.printEven();
		
		Thread oddThread = new Thread(runnable);
		Thread evenThread = new Thread(runnable2);
		
		oddThread.start();
		evenThread.start();
	
	}
}

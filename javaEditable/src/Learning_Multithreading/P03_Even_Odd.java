package Learning_Multithreading;

class Even extends Thread{
	@Override
	public void run() {
		for(int i = 2; i<= 20; i+= 2) {
			System.out.println("Even: " + i);
		}
	}
}

class Odd extends Thread{
	@Override
	public void run() {
		for (int i = 1; i <= 20; i+= 2) {
			System.out.println("Odd: " + i);
		}
	}
}

public class P03_Even_Odd {
	public static void main(String[] args) {

		Even even = new Even();
		Odd odd = new Odd();
		even.start();
		odd.start();
	} 
}

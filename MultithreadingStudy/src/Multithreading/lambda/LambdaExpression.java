package Multithreading.lambda;

public class LambdaExpression {

	public static void main(String[] args) {
		 //NORMAL WAY
		Runnable r = new Runnable() {
			
			@Override
			public void run() {
				System.out.println("Hello");
				
			}
		};
		
		//LAMBDA WAY
		Runnable r1 = () -> System.out.println("WORLD");
		Thread t2 = new Thread(r1);
		t2.start();
		
		//aur chota karo 18 line me r1 ke jaga pura lamda dal do
		//Na implementaion na runnable
		Thread t3 = new Thread(() -> System.out.println("beauti"));
		t3.start();
		
		//ab chaye to me logical bhi likh sakta hu
		Thread t4 = new Thread(() -> {
			for (int i = 0; i < 10; i++) {
				System.out.println("Go to sleep");
			}
		});
		t4.start();
		
		Thread t1 = new Thread(r);
		t1.start();

	}

}

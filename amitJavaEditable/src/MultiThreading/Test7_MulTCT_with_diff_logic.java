package MultiThreading;

class AddThread extends Thread{
	@Override
	public void run(){
		int sum = 1;
		for(int i = 1; i<=20; i++) {
			sum += i;
			System.out.println("sum= "+ sum);
		}
		
	}
	
}

class SubThread extends Thread{
	@Override
	public void run() {
	
	int sub = 1;
	for(int i= 1 ; i<= 20 ; i++) {
		sub -= i;
		System.out.println("sub= "+ sub);
	}
	}
}



public class Test7_MulTCT_with_diff_logic {

	public static void main(String[] args) {

			System.out.println("Main start");
			
			AddThread mt =new AddThread();
			mt.start();
			
			SubThread mt1 = new SubThread();
			mt1.start();
			
			System.out.println("main stop");
	}

}

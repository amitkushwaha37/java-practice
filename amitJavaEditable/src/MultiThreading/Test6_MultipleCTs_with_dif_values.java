package MultiThreading;


class MyThread8 extends Thread{
	
	private int x;
	
	public MyThread8(int x) {
		this.x = x;
	}	
		@Override
		public void run() { //TH-0{this[mt1(x=10)]}    TH-1{this[mt2(x=15)]
			for(int i = 1; i<=x; i++) {
				System.out.println(getName() +"run i "+ i);
			}
		}
	}
	
	




public class Test6_MultipleCTs_with_dif_values {

	public static void main(String[] args) {
		System.out.println("Main start");
		
		MyThread8 mt =new MyThread8(10);
		mt.start();
		
		MyThread8 mt1 = new MyThread8(20);
		mt1.start();
		
		System.out.println("main stop");
	}
}

package MultiTasking;

class A1{
	synchronized public void demo1(B1 ref) {
		System.out.println("demo1 method");
		try {
			wait();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ref.test1();
	}
	synchronized public void test2(){
		System.out.println("test2");
		notify();
	}
}
class B1{
	synchronized public void demo2(A1 ref) {
		System.out.println("demo2 method");
		ref.test2();
	}
	synchronized public void test1(){
		System.out.println("test1");
	}
}

public class P05_Synchronizing_Deadlock extends Thread {
		A1 a = new A1();
		B1 b = new B1();
		@Override
		public void run() {
			a.demo1(b);
		}
		
		public void m1() {
			b.demo2(a);
		}
	public static void main(String[] args) {
		P05_Synchronizing_Deadlock d =new P05_Synchronizing_Deadlock();
		d.start();
		d.m1();
	}
}

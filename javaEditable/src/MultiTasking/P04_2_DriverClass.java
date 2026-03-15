package MultiTasking;

import java.io.FileNotFoundException;

class A extends Thread {
	P04_1_DataInconsistency ref;
	A(P04_1_DataInconsistency ref){
		this.ref = ref;
	}
	@Override
	public void run() {
		try {
			ref.writeIntoFile();
		} catch (FileNotFoundException | InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
class B extends Thread{
	P04_1_DataInconsistency ref;
	B(P04_1_DataInconsistency ref){
		this.ref = ref;
	}
	@Override
	public void run() {
		ref.modifyData("kiwi");
	}
}
public class P04_2_DriverClass {
	public static void main(String[] args) {
		P04_1_DataInconsistency ref = new P04_1_DataInconsistency();
		A t1 = new A(ref);
		B t2 = new B(ref);
		
		t1.start();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		t2.start();
	}
}

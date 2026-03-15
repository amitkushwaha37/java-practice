package PracticeProgramming;

public class LoopRevision1 {

	public static void main(String[] args) {

//		for(int i =0; i<=10 ; i++) {
//			if(i % 2==0) {
//				System.out.println(i);
//			}
//		}
	//	System.out.println("--------hhj---");
		
		for (int i = 1; i <=20; i++) {
			if(i % 3==0 && i % 5==0) {
				break;
			}
			if(i % 6==0) {
				continue;
			}
			System.out.println(i);
		}
	}

}

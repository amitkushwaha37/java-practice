package BinaryQuestions;

public class P04_BinaryToDecimal {

	public static void main(String[] args) {
		
//		1010= 1*2(3)+0*2(2)+1*2(1)+0*2(0)
		
		int n =1010;
		int sum =0;
		//int k=0;
		int k =1;
		while(n != 0) {
			int dig= n % 10;
			sum = sum + dig * k;
			
		//	sum =sum + dig* pows(2 , k++); 
			n=n/10;
			k=k*2;
		}
System.out.println(sum);
	}

	private static int pows(int i, int j) {
	int k=1;
	for (int k2 = 1; k2 <=j; k2++) {
		k = k * i;
	}
		return k;
	}

}

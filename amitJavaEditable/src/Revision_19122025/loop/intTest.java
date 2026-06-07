package Revision_19122025.loop;

public class intTest {

	public static void main(String[] args) {
		
		int[] num= {3,5,6,7,8,9,1};
		
		int n=9;
		
		for(int i = 0;i<num.length; i++) {
			
			for (int j = i+1; j < num.length; j++) {
				if(num[i] + num[j] ==n) {
					System.out.println(i + " " + j);
				}
			}
			
			if(n==num[i]) {
				System.out.println(i);
			}
		}

	}

}







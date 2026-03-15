package Arrays;

public class P04_SumOFPrimeElements {

	public static void main(String[] args) {
		
		int [] num = {3,6,5,9,7};
		int sum=0;
		for (int i = 0; i < num.length; i++) {
			System.out.println(num[i]);
			
			 int n = num[i];
			 int count=0;
			for (int j = 1; j <= n; j++) {
				
				
				if (n % j==0) {
					count++;
				}
			}
			if(count==2) {
				sum += n;
			}
		}
		System.out.println(sum);
		
	}
}

package questionPractice;

//
public class CountPrimeNumLessthanN {

	public static void main(String[] args) {
		int n = 11;
		int total = 0;
		
		for(int a = 1;a<n;a++) {
			int count = 0;
			
			for(int i = 1;i<=a;i++) {
				if(a % i == 0) {
					count++;
					
				}
			}
			if(count == 2) {
				total++;
			}
		}
		System.out.println(total);
	}

}

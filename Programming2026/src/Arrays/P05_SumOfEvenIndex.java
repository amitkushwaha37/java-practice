package Arrays;

public class P05_SumOfEvenIndex {

	public static void main(String[] args) {
		
		int n[] = {1,2,3,4,5,6,7,8,9,10};
		int sum=0;
		for (int i = 0; i < n.length; i++) {
			if(i %2==0) {
				sum=sum+n[i];
			}
		}
		System.out.println(sum);
	}

}

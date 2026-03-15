package Arrays;

public class P13_SearchMissingElementInArray {

	public static void main(String[] args) {
		
		int a[] = {9,6,4,2,3,5,7,1};
		int n = a.length+1;     //   beacuse i know 1 number is missing  so len + 1
		int sum= n*(n+1)/2;
		int sum1=0;
		for (int i = 0; i < a.length; i++) {
			sum1 += a[i];
		}
		
		System.out.println(sum-sum1);
	}
}

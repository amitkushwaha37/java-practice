package Arrays;

public class P06_LargestNumberInArray {

	public static void main(String[] args) {
		int a[] = {4, 2, 3, 5, 7, 1, 0};
		int large = Integer.MIN_VALUE;
		
		for(int i = 0;i<a.length;i++) {
			if(a[i] > large) {
				large = a[i];
			}
		}
		System.out.println(large);
	}

}

package Arrays;

public class P08_SecondLargestNumberInArray {

	public static void main(String[] args) {
	
		int a[] = {4, 2, 3, 5, 7, 1, 0};
		int large = Integer.MIN_VALUE;
		int slarge = Integer.MIN_VALUE;
		
		for(int i = 0;i<a.length;i++) {
			if(a[i] > large) {
				slarge = large;
				large = a[i];
			}else if(a[i] > slarge && a[i] != large) {
				slarge = a[i];
			}
		}
		System.out.println(large);
		System.out.println(slarge);
	}
}

package Arrays;

public class P08_SecondLargestNumberInArray {

	public static void main(String[] args) {
		int a[] = {4, 3, 2, 5, 7, 1, 0};
		
		int large= Integer.MIN_VALUE;
		int large2= Integer.MIN_VALUE;
		
		for (int i = 0; i < a.length; i++) {
			if (a[i]>large) {
				
				large2 =large;
				large=a[i];	
			}else if(a[i] > large2 && a[i] != large) {
				large2=a[i];
			}
		}
		System.out.println(large2);
		
	}

}

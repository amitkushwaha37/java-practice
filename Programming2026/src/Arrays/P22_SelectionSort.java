package Arrays;

public class P22_SelectionSort {

	public static void main(String[] args) {
		
		int[] a = {3,5,4,1,2};
		for (int i = 0; i < a.length; i++) {
			int min =i;
			for (int j = i+1; j < a.length; j++) {
				if (a[j]<a[min]) {
					min = j;
				}
			}
			int temp = a[i];
			a[i]= a[min];
			a[min]=temp;
			
		}
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}

	}

}

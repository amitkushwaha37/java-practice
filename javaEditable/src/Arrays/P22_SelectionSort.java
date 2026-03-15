package Arrays;
/* In Selection sort the selected element of index is replaced with the lowest element in the array
 * 
 * */

public class P22_SelectionSort {

	public static void main(String[] args) {
		int[] a = {3,5,4,1,2};
		for (int i = 0; i < a.length; i++) {
		// we are assuming the first index is the smallest
			int min = i; // variable to store the index of the smallest element
			
		// to compare with the further element in the array
			for (int j = i + 1; j < a.length; j++) { 
				if(a[j] < a[min]) {
					min = j;
				}
			}
		//replacing the the min element with the selected element
			int temp = a[i];
			a[i] = a[min];
			a[min] = temp;
		}
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
	}

}

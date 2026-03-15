package Arrays;

public class P25_Reverse_Array {

	public static void main(String[] args) {
		int a[] = {5, 8, 3, 2, 4};
		
		logic1(a);
		logic2(a);
		
	}
	public static void logic1(int a[]) {
		
		for (int i = a.length - 1; i>=0; i--) {
			System.out.print(a[i] +" ");
		}
		System.out.println();
	}
	public static void logic2(int a[]) {
		int i = 0;
		int j = a.length- 1;
		
		while(i < j) {
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;
			
			i++;
			j--;
		}
		for(int k = 0;k<a.length;k++) {
			System.out.print(a[k] + " ");
		}
	}
}

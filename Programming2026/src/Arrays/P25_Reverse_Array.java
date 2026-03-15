package Arrays;

public class P25_Reverse_Array {

	public static void main(String[] args) {
		
		int[] a = {3,5,4,1,2};
		
		int s=0;
		int rev = a.length-1;
		
		for (int i = rev; i>=0; i--) {
			System.out.print(a[i] + " ");
		}
		
		System.out.println();
		while(s < rev){
			
			int temp = a[s];
			a[s]=a[rev];
			a[rev]=temp;
			
			s++;
			rev--;
		}
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}

	}

}

package Arrays;

public class P07_SmallestNumberInArray {

	public static void main(String[] args) {
		int a[] = {4, 2, 3, 5, 7, 1, 0};
		int Smallest = Integer.MAX_VALUE;
		
		for(int i = 0;i<a.length;i++) {
			if(a[i] < Smallest) {
				Smallest = a[i];
			}
		}
		System.out.println(Smallest);
	}

}

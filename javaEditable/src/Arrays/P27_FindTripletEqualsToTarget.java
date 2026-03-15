package Arrays;

public class P27_FindTripletEqualsToTarget {

	public static int main(String[] args) {
		int a[] = {1, 2, 3, 4, 5, 6};
		
		int target = 9;
		
		for (int i = 0; i < a.length; i++) {
			for (int j = i+1; j < a.length; j++) {
				for (int k = j+1; k < a.length; k++) {
					if(a[i] + a[j] + a[k] == target) {
						System.out.println(a[i] +" "+a[j]+" "+ a[k]);
						return i;
					}
				}
			}
		}
	}

}

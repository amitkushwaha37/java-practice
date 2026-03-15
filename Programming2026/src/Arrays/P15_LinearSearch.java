package Arrays;

public class P15_LinearSearch {

	public static void main(String[] args) {
		
		int[] a = {7,5,1,3,8,9};
		int x= 9;
		int index=-1;
		for (int i = 0; i < a.length; i++) {
			if(a[i]==x) {
				index=i;
				break;
			}
		}
		if(index==-1) {
			System.out.println("Index not present");
		}else {
			System.out.println(index);
		}

	}

}

package Arrays;

public class P15_LinearSearch {

	public static void main(String[] args) {
		int[] a = {7,5,1,3,8};
		int  x = 5;
		int index = -1;//to store the index of element of an array
		
		for(int i =0;i < a.length;i++) {
			if(a[i] == x) {
				index = i;
				break;
			}
		}
		
		if(index == -1) {
			System.out.println("index not present");
		}
		else {
			System.out.println(index);
		}
	}
}

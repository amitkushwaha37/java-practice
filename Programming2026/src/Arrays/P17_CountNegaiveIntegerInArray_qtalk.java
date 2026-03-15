package Arrays;

public class P17_CountNegaiveIntegerInArray_qtalk {

	public static void main(String[] args) {
		
		int [] a = {1,3,-4,-7,8};
		
		int count=0;
		for (int i = 0; i < a.length; i++) {
			if(a[i] <0) {
				count++;
			}
		}
		System.out.println(count);

	}

}

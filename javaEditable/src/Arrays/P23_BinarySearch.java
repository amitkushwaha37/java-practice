package Arrays;

import java.util.Arrays;

public class P23_BinarySearch {

	public static void main(String[] args) {
		int[] a ={11, 22, 33, 44, 55, 66, 77, 88};
		int x = 55;
		Arrays.sort(a);
		int sp = 0;
		int ep = a.length - 1;
		int mp = (sp + ep)/2;
		
		while(sp <= ep) {
			if(x == a[mp]) {
				System.out.println("the index is " + mp);
				break;
			}else if(x > a[mp]) {
				sp = mp + 1;
			}else {
				ep = mp - 1;
			}
			mp = (sp + ep)/2;// update the mp respect to the condition above
		}
		if(sp > ep) {   //because we done ascendig means sort
			System.out.println("element is not present in the given array");
		}
	}
}


package Arrays;

import java.util.Arrays;

public class P23_BinarySearch {

	public static void main(String[] args) {
		
		int[] a = {3,5,4,1,2};
		
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		
		int x= 5;
		int sp = 0;
		int ep = a.length-1;
		int mp= (sp+ep)/2;
		
		while(sp <= ep) {
			if(x == a[mp]) {
				System.out.println(" Value of Index " + mp);
				break;
			}else if(x> a[mp]) {
				sp = mp+ 1;
			}else if(x< a[mp]) {
				ep = mp-1;
			}
			mp = (sp+ep)/2;
		}
		if(sp>ep) {
			System.out.println("Index not present");
		}
		

	}

}

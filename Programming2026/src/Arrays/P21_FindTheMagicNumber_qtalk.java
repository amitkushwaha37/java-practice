package Arrays;

import java.util.Arrays;

public class P21_FindTheMagicNumber_qtalk {

	public static void main(String[] args) {
		
		//copy to new array length as well data , do int a[] in ascending order(bubble sort) , phir compare both both array if the element in particular index are same ,//if same than it is good number and if its different than it is bad number. 
		// /magic number = sum of good number - sum of bad number
		int a[] = {0,4,0,0,1,3,4,1,0,2};
		int b[] = new int[a.length];
		
		for (int i = 0; i < b.length; i++) {
			b[i]=a[i];
		}
		//int b[] = a.clone();
		
		 // STEP 2: sort a using Arrays.sort()
      //  Arrays.sort(a);       

		for (int i = 0; i < b.length; i++) {
			for (int j = i+1; j < b.length; j++) {
				if(a[i]>a[j]) {
					int temp = a[i];
					a[i]=a[j];
					a[j]= temp;
				}
			}
		
		}

		int good=0;
		int bad=0;
		
		for (int i = 0; i < a.length; i++) {
		//	System.out.println(a[i]);
			if(a[i]==b[i]) {
				good= good + a[i];
			}else {
				bad = bad + b[i];
			}
		}
		
		System.out.println(good-bad);
	}

}

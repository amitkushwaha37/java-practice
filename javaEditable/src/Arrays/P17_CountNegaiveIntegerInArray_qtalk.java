package Arrays;

//counting the number of negative integer is present in the collection or the array;
//question screenshot is present in the Qtalk (date 17-1-24)
import java.util.Scanner;

public class P17_CountNegaiveIntegerInArray_qtalk {

	public static void main(String[] args) {
		int [] a = {1,3,-4,-7,8};
		
		for(int i = 0;i< a.length;i++) {
			System.out.print(a[i] + " ");
		}
		int count = 0;
		for(int i = 0;i< a.length;i++) {
			if(a[i] < 0) {
				count++;
			}
		}				
		System.out.println(" ");
		System.out.println(count);

	}

}

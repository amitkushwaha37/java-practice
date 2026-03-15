package Arrays;
//magic number = sum of good number - sum of bad number
//


public class P21_FindTheMagicNumber_qtalk {

	public static void main(String[] args) {
		int a[] = {0,4,0,0,1,3,4,1,0,2};
		
		int b[] = new int[a.length];//copying elements of a into b
		//int c = a.clone();
		//int d = Arrays.copyOF(a,a.length);
		
		for (int i = 0; i < b.length; i++) {
			b[i] = a[i];
		}
		
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
		
		//initializing good and bad variable
		int good = 0;
		int bad = 0;
		
		//sorting the array in ascending order
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if(a[i] > a[j]) {
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		System.out.println();
		
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+ " ");
		}	
		System.out.println(" ");
		
		//magic number = good - bad;
		for (int i = 0; i < a.length; i++) {
	//comparing both array if the element in particular index are same 
	//if same than it is good number and if its different than it is bad number.
			if(a[i] == b[i]) { 
				good = good + a[i];
			}else {
				bad = bad + a[i];
			}
		}
		//printing magic number
		System.out.println(good + " " + bad);
		System.out.println(good - bad);

	}
}

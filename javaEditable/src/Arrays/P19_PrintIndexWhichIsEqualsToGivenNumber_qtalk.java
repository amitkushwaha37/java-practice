package Arrays;
//given an array of integers nums and an integer target
//,return indices of the two number such they add up to the target;

public class P19_PrintIndexWhichIsEqualsToGivenNumber_qtalk {

	public static void main(String[] args) {
		int target = 9;
		int a[] = {2,7,11,15};
		
		for (int i = 0; i < a.length; i++) { // for printing element of array
			System.out.print(a[i] + " ");
		}

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if(a[i] + a[j] == target) {	
					System.out.print(" ");
					System.out.print(i +","+j);
					return;//if we are getting two possible index(adding = target)
				}
			}
		}
	}
}

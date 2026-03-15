package String;

public class P28_Sort_String {

	public static void main(String[] args) {
		String[] a = {"chai","vadapav","samosa","idli","biscuit"};
		
		for (int i = 0; i < a.length; i++) {
			for (int j = i+1; j < a.length; j++) {
				if(a[i].compareTo(a[j]) > 0) { // if string has capital character(eg: "Vadapav") 
					//than it will display at the top because its ASCII value is lower than
					//the the lowerCase alphabet for that we use ignoreCase(eg: a[i].compareToIgnoreCasea[j])
					String temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		for(String s1 : a) {
			System.out.println(s1);
		}
	}

}

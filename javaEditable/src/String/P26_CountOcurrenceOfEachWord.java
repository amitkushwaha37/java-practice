package String;

public class P26_CountOcurrenceOfEachWord {

	public static void main(String[] args) {
		String s = "java is coding lang java is used for coding";
		String [] a = s.split(" ");
		
		boolean [] b = new boolean[a.length];
		
		for (int i = 0; i < a.length; i++) {
			if(b[i] == false) {
				int count = 1;
				for (int j = i + 1; j < a.length; j++) {
					//we can write a[i] == a[j] because string is immutable cannot be compared with ==
					if(a[i].equals(a[j])) {
						count++;
						b[j] = true;
					}
				}
				System.out.println(a[i] +" " + count);
			}
		}
	}
}
			

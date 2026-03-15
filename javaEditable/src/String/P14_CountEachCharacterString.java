package String;
// count the occurrence of the character in the string without using collection
public class P14_CountEachCharacterString {

	public static void main(String[] args) {
		String s = "maharashtra";
		//by default boolean will have false value in it
		boolean b[] = new boolean[s.length()];
		
		for (int i = 0; i < s.length(); i++) {
			//if iterated index is false than count
			if(b[i] == false) {
				int count =1;
				for (int j = i+1; j < s.length(); j++) {
					//if(s.charAt(i) == s.charAt(j)) {
						if(s.charAt(i) == s.charAt(j)) {
						count++;
						b[j] = true;//declare duplicate element true in the boolean array to not recheck the element in the string
					}
				}
				System.out.println(s.charAt(i)+ " = "+ count);
			}
			
		}
	}

}

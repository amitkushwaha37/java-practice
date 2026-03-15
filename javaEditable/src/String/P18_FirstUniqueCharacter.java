package String;

// print the index of the first unique character
public class P18_FirstUniqueCharacter {

	public static void main(String[] args) {
		String s = "statistics";
		
		int index = -1;
		boolean b[] = new boolean[s.length()];
		for (int i = 0; i < s.length(); i++) {
			if(b[i] == false) {
				int count = 1;
				for (int j = i+1; j < s.length(); j++) {
					if(s.charAt(i) == s.charAt(j)) {
						count ++;
						b[j] = true;
					}
				}
				if(count == 1) {
					index = i;
					break;
				}
			}
		}
		System.out.println(index);
	}

}

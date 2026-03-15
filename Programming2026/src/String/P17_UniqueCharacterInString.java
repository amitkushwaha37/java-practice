package String;

public class P17_UniqueCharacterInString {

	public static void main(String[] args) {
		String s = "elephant";
		
		boolean [] b = new boolean[s.length()];
		
		for(int i= 0; i< b.length; i++) {
			if(b[i]==false) {
				int count=1;
				
				for (int j = i+1; j < b.length; j++) {
					if(s.charAt(i)== s.charAt(j)) {
						count++;
						b[j]=true;
					}
				}
				
				if(count ==1) {
					System.out.println(s.charAt(i) + " = "+ count);
				}
			}
		}

	}

}

package String;

//count the occurrence of the character in the string without using collection

public class P14_CountEachCharacterString {

	public static void main(String[] args) {
		
		String s= "amitamitk";
		
		char[]c = s.toCharArray();
		
		boolean [] b= new boolean[c.length];
		
		for (int i = 0; i < b.length; i++) {
			if(b[i]==false) {
				int count = 1;
				for (int j = i+1; j < b.length; j++) {
					if(c[i]==c[j]) {
						count++;
						b[j]=true;
					}
				}
				System.out.println(c[i] + "=" + count);
			}
		}

	}

}

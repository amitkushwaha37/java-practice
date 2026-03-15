package String;

public class P28_AnagramOrNot {

	public static void main(String[] args) {
		String s1 = "act";
		String s2 = "cat";
		
		boolean b = true;
		
		if(s1.length() !=s2.length()) {
			System.out.println("not anagram");
			b=false;
		}else {
			char[]c=s1.toCharArray();
			char[]c1=s2.toCharArray();
			
			sort(c);
			sort(c1);
			
			for (int i = 0; i < c1.length; i++) {
				if(c[i]!=c1[i]) {
					b=false;
				}
			}
			if(b==true) {
				System.out.println("anagram");
			}else {
				System.out.println("not a naagram");
			}
		}
	}

	private static void sort(char[] c) {
		
		for (int i = 0; i < c.length; i++) {
			for (int j = i+1; j < c.length; j++) {
				if(c[i]> c[j]) {
					char temp = c[i];
					c[i]=c[j];
					c[j]=temp;
				}
			}
		}
		
	}

}

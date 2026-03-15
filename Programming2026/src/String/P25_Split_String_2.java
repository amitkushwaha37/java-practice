package String;

public class P25_Split_String_2 {

	public static void main(String[] args) {
		
		String s = "i evol ot od gnidoc";
		
		String [] a=s.split(" ");
		
		for (int i = a.length-1; i >=0; i--) {
			String rev="";
			for (int j = a[i].length()-1; j >=0; j--) {
				rev=rev + a[i].charAt(j);
			}
			System.out.print(rev + " ");
		}

	}

}

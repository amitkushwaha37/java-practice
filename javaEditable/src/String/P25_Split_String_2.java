package String;

public class P25_Split_String_2 {

	public static void main(String[] args) {
		String s = "i evol ot od gnidoc";
		String[] a = s.split(" ");
		
		for (int i = a.length-1; i >= 0; i--) {
			String o = a[i];
		//System.out.println(o);
			String rev = "";
			for (int j = o.length()-1; j >= 0; j--) {
				rev = rev + o.charAt(j);
			}
			System.out.print(rev + " ");
		}
	}
}

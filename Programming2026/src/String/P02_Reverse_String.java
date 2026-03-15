package String;

public class P02_Reverse_String {

	public static void main(String[] args) {


		String name = "amit";
		
		String rev="";
		
		for (int i = name.length()-1; i >=0; i--) {
			rev= rev +name.charAt(i);
		}
		System.out.println(rev);

	}

}

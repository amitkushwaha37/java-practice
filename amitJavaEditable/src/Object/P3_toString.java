package Object;

class employer{
	String s ;
	
	employer(String s){
		this.s = s;
	}
	
	@Override
	public String toString() {
		return "employer [ s = " + s + "]"; 
	}
}

public class P3_toString {

	public static void main(String[] args) {
		employer e = new employer("amit");
		System.out.println(e);
	}

}

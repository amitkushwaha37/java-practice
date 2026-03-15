package Object;


class Students{
	int id = 10;
	
	@Override
	public int hashCode() {
		return id;
	}
}
public class P2_HashCode {

	public static void main(String[] args) {
		
		Students s = new Students();
		System.out.println(s);
		System.out.println(s.hashCode());
		

	}

}

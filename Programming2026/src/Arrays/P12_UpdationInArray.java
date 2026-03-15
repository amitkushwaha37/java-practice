package Arrays;

public class P12_UpdationInArray {

	int a[] = {4, 2, 3, 5, 7, 1, 0};
	public static void main(String[] args) {
		P12_UpdationInArray p = new P12_UpdationInArray();
		p.update(12,2);
		System.out.println(p.toString());
	}

	public void update(int num,int index) {
		a[index]=num;
	}
	
	public String toString() {
		String res = "";
		System.out.print("[");
		for(int i = 0;i < a.length; i++) {
			res = res + a[i] + " ";
		}
		res = res + "]";
		return res;
	}
}

package Arrays;

public class P12_UpdationInArray {
		int []a = {11,2,33,44};
	public static void main(String[] args) {
		P12_UpdationInArray ref = new P12_UpdationInArray();
		System.out.println(ref);
		ref.update(1,22);
		System.out.println(ref);
	}
	public void update(int index, int element) {
		if (index < 0 || index >= a.length) {
			System.out.println("Index does Exist");
		}else {
			a[index] = element;
		}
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

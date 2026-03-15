package Arrays;

public class P11_DeletionInArray {
	int a[] = {11,33,2,44};

	public static void main(String[] args) {
		P11_DeletionInArray ref = new P11_DeletionInArray();
		
		System.out.println(ref);
		ref.removeFirst();
		System.out.println(ref);
		ref.remove();
		System.out.println(ref);
		ref.remove(1);
		System.out.println(ref);
	}
	public void remove() { // remove from last
		if(a.length == 0) {
			System.out.println("the array is empty");
		}else {
			int[] b = new int[a.length - 1];
			for(int i = 0; i < b.length; i++) {
				b[i] = a[i];
			}
			a = b;
		}
	}
	public void removeFirst() { // remove from first
		if(a.length == 0) {
			System.out.println("the array is empty");
		}else {
			int b[] = new int[a.length - 1];
			for(int i = 0; i < b.length; i++) {
				b[i] = a[i + 1];
			}
			a = b;
		}
	}
	public void remove(int index) { // remove the element of given index
		if(index < 0 || index > a.length) {
			System.out.println("the index not exist");
		}else {
			int[] b = new int[a.length - 1];
			for(int i = 0; i < b.length; i++) {
				if(i < index) {
					b[i] = a[i];
				}else {
					b[i] = a[i+1];
				}
			}
			a=b;
		}
	}
	public String toString() {
		String res ="";
		System.out.print("[");
		for(int i = 0; i < a.length; i++) {
			res = res + a[i] + " ";
		}
		res = res + "]";
		return res;
	}
}

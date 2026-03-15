package javaEditable;

public class InsertionArrayPractice {
	int a[] = {};
	public static void main(String[] args) {
		InsertionArrayPractice ref = new InsertionArrayPractice();
		System.out.println(ref);
		ref.addFirst(10);
		System.out.println(ref);
		ref.add(23,1);
		System.out.println(ref);
		ref.add(30);
		System.out.println(ref);
		ref.add(40);
		System.out.println(ref);
	}

	public void addFirst(int element) {
		int b[] = new int[a.length + 1];
		b[0] = element;
		for(int i = 0;i < a.length; i++) {
			b[i] = a[i];
		}
		a = b;
	}
	public void add(int element, int index) {
		int b[] = new int[a.length + 1];
		b[index] = element;
		for(int i = 0;i < a.length; i++) {
			if(i < index) {
				b[i] = a[i];
			}else {
				b[i+1] = a[i];
			}
		}
		a = b;
	}
	public void add(int element) {
		int b[] = new int[a.length + 1];
		b[b.length - 1] = element;
		for(int i = 0; i < a.length; i++) {
			b[i] = a[i];
		}
		a=b;
	}
	public String toString() {
		String res = "";
		System.out.print("[");
		for(int i = 0; i < a.length; i++) {
			res = res + a[i] + " ";
		}
		res = res + "]";
		return res;
	}

}

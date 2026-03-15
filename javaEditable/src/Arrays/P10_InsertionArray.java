package Arrays;

 class P10_InsertionArray {
	int a[] = {};
	
	public static void main(String[] args) {
		P10_InsertionArray ref = new P10_InsertionArray();
		System.out.println(ref);
		ref.add(10);
		System.out.println(ref);
		ref.add(20);
		System.out.println(ref);
		ref.add(23,1);
		System.out.println(ref);
		ref.add(30,2);
		System.out.println(ref);
		ref.add(66);
		System.out.println(ref);
		ref.addFirst(99);
		System.out.println(ref);
		ref.addFirst(89);
		System.out.println(ref);
		ref.add(28);
		System.out.println(ref);
		
		
	}
	public void add(int element, int index ) {
		int b[] = new int[a.length + 1];
		for(int i = 0; i< a.length; i++) {
			 if(i < index) {
				 b[i]=a[i];
			 }else {
				 b[i+1] = a[i];
			 }
		}
		b[index] = element;
		a=b;
	}
	
	public void add(int element) {
		int b[] = new int[a.length+1];
		b[b.length -1] = element;
		for(int i = 0; i< a.length; i++) {
			b[i] =a[i];
		}
		a=b;
	}
	
	public void addFirst(int element) {
		int b[] = new int[a.length + 1];
		b[0] = element;
		for(int i = 0; i < a.length; i++) {
			b[i+1] = a[i];
		}
		a=b;
	}
	public String toString() {
		String res = "";
		System.out.print("[");
		for(int i = 0; i < a.length; i++) {
			res= res + a[i] + " ";
			//System.out.println(res);
		}
		res = res + "]";
		//System.out.println(res);
		return res;
	}

}

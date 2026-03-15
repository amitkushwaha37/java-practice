package Arrays;

public class P11_DeletionInArray {

	int a[]= {2,3,4,5,7};
	
	public static void main(String[] args) {
		P11_DeletionInArray p = new P11_DeletionInArray();
		p.del();
		p.firstDel();
		p.midDel(1);
		System.out.println(p);

	}

	public  void del() {
		int b[]= new int[a.length -1];
		for (int i = 0; i < b.length; i++) {
			b[i]=a[i];
		}
		a=b;
		
	}
	
	public void firstDel() {
		int b[] = new int[a.length-1];
		for (int i = 0; i < b.length; i++) {
			b[i]=a[i+1];
		}
		a=b;
	}
	
	private void midDel(int index) {
		int b[] = new int[a.length-1];
		for (int i = 0; i < b.length; i++) {
			if(i<index) {
				b[i]=a[i];
			}else {
				b[i]=a[i+1];
			}
		}
		a=b;

	}
	
	
	public String toString() {
		
		String res =" ";
		
		System.out.print("[");
		for (int i = 0; i < a.length; i++) {
			res = res + a[i] + " ";
		}
		res= res + "]";
		return res;
	}
}

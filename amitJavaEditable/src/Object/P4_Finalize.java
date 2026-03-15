package Object;




public class P4_Finalize {
	
	protected void finalize() {
		System.out.println("clean up activity");
	}

	public static void main(String[] args) {
		
		P4_Finalize f = new P4_Finalize();
		f=null;
		System.gc();
	}

}

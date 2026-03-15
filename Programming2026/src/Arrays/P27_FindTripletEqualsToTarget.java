package Arrays;

public class P27_FindTripletEqualsToTarget {

	public static void main(String[] args) {
		
		int a[] = {1, 2, 3, 4, 5, 6};
		
		int terget=93;
		boolean b = false;
		for (int i = 0; i < a.length; i++) {
			for (int j = i+1; j < a.length; j++) {
				for (int j2 = j+1; j2 < a.length; j2++) {
					if(a[i]+a[j]+a[j2]==terget) {
						System.out.println(a[i] + " " + a[j] + " "  +a[j2] );
						b=true;
					}
					
				}
			}
		}
		if(!b) {
			System.out.println("Not posibble");
		}

	}

}

package Arrays;

public class P18_FindTheLeaderInArray {

	public static void main(String[] args) {
		int a[] = {8,7,4,3,5,2};
				
		for (int i = 0; i < a.length; i++) {
			boolean isLeader = true;//default
			for (int j = i + 1; j < a.length; j++) {
				if(a[i] < a[j]) {
					isLeader = false;
					break;//once false the iteration will stop
				}
			}
			if(isLeader) {
				System.out.print(a[i] + " ");
			}
		}				
	}
}

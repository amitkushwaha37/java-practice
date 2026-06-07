package Interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondHighestNum {

	public static void main(String[] args) {

		// 1. find the second highest number in the list.

		List<Integer> secH = Arrays.asList(2, 4, 5, 2, 8, 9, 7, 11, 33, 33);

		int a = secH.stream().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().orElse(null);
		System.out.println(a);
		
		System.out.println("=============================");

		String st = "3213565489";

		// without converting
		Character count = st.chars().mapToObj(s -> (char) s).distinct().sorted(Comparator.reverseOrder()).skip(1)
				.findFirst().orElse(null);
		System.out.println(count);

		// // char → int convert map(s -> s -'0') 8 ka ascii 56 and 0 ka 48 == 56-48= 8
		int count1 = st.chars().mapToObj(s -> (char) s).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst()
				.map(s -> s - '0').orElse(null);
		System.out.println(count1);
		
		System.out.println("===============int ============");
		
		int i =234567;
		
		Character count11 = String.valueOf(i).chars().mapToObj(s -> (char) s).distinct().sorted(Comparator.reverseOrder()).skip(1)
				.findFirst().orElse(null);
		System.out.println(count11);
		
		

		
		System.out.println("===========arrays==========");
		
		String [] s = {"8","9","4","7","8","7","7"};
		
		String h=Arrays.stream(s).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
		
		System.out.println(h);
		
		int [] sw = {3,4,5,6,7,8,4,5,6};
		
		int j=Arrays.stream(sw).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
		System.out.println(j);
	}

}

package String;

public class P26_CountOcurrenceOfEachWord {

	public static void main(String[] args) {
		
		String s = "java is coding lang java is used for coding";
		String [] word = s.split(" ");
		
		boolean b[] = new boolean[word.length];
		
		for (int i = 0; i < b.length; i++) {
			if(b[i]==false) {
				int count=1;
			for (int j = i+1; j < b.length; j++) {
				if(word[i].equals(word[j])) {
					count++;
					b[j]=true;
				}
			}
			System.out.println(word[i] + "=" + count);
		}}

	}

}

package Arrays;

public class P24_PalindromeArray {

	public static void main(String[] args) {
		int a[] = {5, 8, 4, 8, 5};
		
		boolean isPalindrome = true;
		
		int start = 0;
        int end = a.length - 1;

        // Iterate from both ends towards the center
        while (start < end) {
            // If elements at the current positions are not equal, it's not a palindrome
            if (a[start] != a[end]) {
                isPalindrome = false;
            }
            // Move to the next positions
            start++;
            end--;
        }
		if(isPalindrome) {
			System.out.println("its is palindrome");
		}else {
			System.out.println("its not a palindrome");
		}
	}

}

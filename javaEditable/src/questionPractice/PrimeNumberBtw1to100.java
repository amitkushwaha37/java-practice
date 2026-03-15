package questionPractice;


public class PrimeNumberBtw1to100 {

	// This program prints all prime numbers from 1 to 100.
	    public static void main(String[] args) {
	        
	        // Loop through numbers from 1 to 100
	        for(int i = 1; i <= 100; i++) { 
	            int count = 0; // Variable to count the number of divisors of 'i'

	            // Loop to check how many numbers can divide 'i' without a remainder
	            for(int j = 1; j <= i; j++) { 
	                if(i % j == 0) { // If 'i' is divisible by 'j'
	                    count++; // Increase the count of divisors
	                }
	            }

	            // A prime number has exactly 2 divisors: 1 and itself
	            if(count == 2) { 
	                System.out.println(i); // Print the prime number
	            }
	        }
	    }
	}

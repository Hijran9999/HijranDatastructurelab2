package ca.centennial.comp254.lab2;

/*
 * COMP254 – Lab 2
 * Exercise 1: Big-O Analysis
 * This class contains example methods and their time complexity analysis.
 */
public class Exercise1_BigO {

    /*
     * Example 1
     * Time Complexity: O(1)
     * Explanation:
     * This method executes a fixed number of statements.
     * The number of operations does not depend on the input size n.
     * 
     * It prints 3 lines.

       No loops.

       It doesn’t matter if input is small or huge — it always does the same 3 operations.

       Meaning:
       Takes the same time no matter what.
       Constant time = O(1).
       
This method prints three messages to the console.
It does not use any loops and always runs the same way.
It demonstrates constant time complexity (O(1)).
     */
	public static void example1() {   // Static method that does not return any value
	    
	    int n = 1000;  // Declare an integer variable n and assign it the value 1000
	    
	    System.out.println("Hey - your input is: " + n);  
	    // Print a message and display the value of n
	    
	    System.out.println("Hmm.. I'm doing more stuff with: " + n);  
	    // Print another message using the same value of n
	    
	    System.out.println("And more: " + n);  
	    // Print a third message using the value of n
	}

    /*
     * Example 2
     * Time Complexity: O(log n)
     * Explanation:
     * The loop variable i is multiplied by 2 in each iteration.
     * Therefore, the loop runs log₂(n) times.
     	Each time, i doubles.
		Example if n = 32:

		1 → 2 → 4 → 8 → 16 → 32
		That’s only 5 steps.

		You are not increasing by 1.

		You are jumping in powers of 2.

 		Meaning:
		The loop runs about log₂(n) times.
 		Very efficient for large inputs.
 		This method prints numbers starting from 1 and doubles the number each time until it reaches n.
Because the number doubles every iteration, the loop runs about log n times.
It demonstrates logarithmic time complexity (O(log n)).
     */
	public static void example2(int n) {  
	    // Static method that takes an integer parameter n
	    
	    for (int i = 1; i < n; i = i * 2) {  
	        // Start i at 1
	        // Continue looping while i is less than n
	        // After each iteration, multiply i by 2 (i doubles each time)
	        
	        System.out.println(i);  
	        // Print the current value of i
	    }
	}


    /*
     * Example 3
     * Time Complexity: O(n log n)
     * Explanation:
     * The outer loop runs n times.
     * The inner loop runs log n times because j doubles each iteration.
     * Total running time is n * log n.
      Meaning:
	  Faster than O(n²), slower than O(n).
	  This method has two loops:

The outer loop runs n times.

The inner loop doubles its value each time (log n times).

It prints pairs of numbers from both loops.
It demonstrates O(n log n) time complexity.
     */
	public static void example3(int n) {  
	    // Static method that takes an integer n

	    for (int i = 1; i <= n; i++) {  
	        // Outer loop runs from 1 to n (inclusive)
	        // Executes n times

	        for (int j = 1; j < n; j = j * 2) {  
	            // Inner loop starts at 1
	            // Doubles j each iteration
	            // Runs log₂(n) times for each i

	            System.out.println(i + ", " + j);  
	            // Print current values of i and j
	        }
	    }
	}


    /*
     * Example 4 – prefixAverage1
     * Time Complexity: O(n^2)
     * Explanation:
     * The outer loop runs n times.
     * The inner loop runs up to j times for each iteration of the outer loop.
     * This results in a quadratic running time.
     * 
     * Very slow for large inputs.
This method calculates the average of the first 1 element, first 2 elements, first 3 elements, and so on.
It uses two nested loops, which makes it slow for large arrays.
It demonstrates quadratic time complexity (O(n²)).
     */
	public static double[] prefixAverage1(double[] x) {  
	    // Static method that takes an array of doubles x
	    // Returns a new array of doubles containing prefix averages

	    int n = x.length;  
	    // Get the size of the input array

	    double[] a = new double[n];  
	    // Create a new array to store the prefix averages

	    for (int j = 0; j < n; j++) {  
	        // Outer loop runs from 0 to n-1
	        // Each iteration calculates the average of the first j+1 elements

	        double total = 0;  
	        // Reset total sum for the current prefix

	        for (int i = 0; i <= j; i++) {  
	            // Inner loop runs from 0 to j
	            // Sums up all elements from the start to index j

	            total += x[i];  
	            // Add current element to total
	        }

	        a[j] = total / (j + 1);  
	        // Calculate the average and store in result array
	    }

	    return a;  
	    // Return the array containing prefix averages
	}

    /*
     * Example 5 – prefixAverage2
     * Time Complexity: O(n)
     * Explanation:
     * The loop runs once through the array.
     * Each iteration performs a constant amount of work.
     * Therefore, the running time is linear.
     * 
     * Only one loop.

		Each iteration does constant work.

		No nested loops.

 		Meaning:
		Work grows directly with input size.
		If input doubles → time doubles.
		This method also calculates prefix averages, but it uses a running total.
It only loops through the array once.
It is much more efficient than prefixAverage1.
It demonstrates linear time complexity (O(n)).
     */
	public static double[] prefixAverage2(double[] x) {  
	    // Static method that takes an array of doubles x
	    // Returns a new array of doubles containing prefix averages

	    int n = x.length;  
	    // Get the size of the input array

	    double[] a = new double[n];  
	    // Create a new array to store the prefix averages

	    double total = 0;  
	    // Initialize a running total to keep track of the sum of elements

	    for (int j = 0; j < n; j++) {  
	        // Loop through each element of the array

	        total += x[j];  
	        // Add the current element to the running total

	        a[j] = total / (j + 1);  
	        // Compute the average for the first j+1 elements
	        // and store it in the result array
	    }

	    return a;  
	    // Return the array containing prefix averages
	}

    /*
     * Main method used to test and demonstrate the examples.
     * This method is not part of the complexity analysis.
     * This is the main method where the program starts.
It calls all other methods to test them and prints their results.
It is used for demonstration purposes.
     */
	public static void main(String[] args) {  
	    // Main method – entry point of the program

	    example1();  
	    // Call example1 method (O(1)) – prints 3 lines

	    example2(32);  
	    // Call example2 method with n = 32 (O(log n)) – prints powers of 2

	    example3(8);  
	    // Call example3 method with n = 8 (O(n log n)) – prints pairs of i and j

	    double[] data = {1, 2, 3, 4, 5};  
	    // Create a sample array of doubles

	    double[] r1 = prefixAverage1(data);  
	    
	    // Call prefixAverage1 (O(n^2)) and store the result in r1

	    double[] r2 = prefixAverage2(data);  
	    // Call prefixAverage2 (O(n)) and store the result in r2

	    System.out.println("\nprefixAverage1:");  
	    // Print a header for the first result

	    for (double v : r1) {  
	        // Enhanced for loop to iterate over all elements in r1
	        System.out.print(v + " ");  
	        // Print each element separated by a space
	    }

	    System.out.println("\nprefixAverage2:");  
	    // Print a header for the second result

	    for (double v : r2) {  
	        // Enhanced for loop to iterate over all elements in r2
	        System.out.print(v + " ");  
	        // Print each element separated by a space
	    }
	}

}


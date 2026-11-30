
import java.util.Scanner;

public class FindLargestOfThreeNumbers {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // Read three numbers from the user
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter third number: ");
        int num3 = sc.nextInt();

        // Approach 1: Using if-else conditions
        int largest1;

        if (num1 >= num2 && num1 >= num3) {
            largest1 = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            largest1 = num2;
        } else {
            largest1 = num3;
        }

        System.out.println("\nApproach 1 - Using if-else:");
        System.out.println("Largest number is: " + largest1);

        // Approach 2: Using Math.max()
        int largest2 = Math.max(num1, Math.max(num2, num3));

        System.out.println("\nApproach 2 - Using Math.max():");
        System.out.println("Largest number is: " + largest2);

        // Approach 3: Using a temporary variable
        int largest3 = num1;

        if (num2 > largest3) {
            largest3 = num2;
        }

        if (num3 > largest3) {
            largest3 = num3;
        }

        System.out.println("\nApproach 3 - Using temporary variable:");
        System.out.println("Largest number is: " + largest3);

        // Close Scanner
        sc.close();
    }
}

/*
 * FLOW OF THE PROGRAM
 *
 * 1. Get three numbers from the user.
 * 2. Find the largest number using three approaches:
 *      a. If-else conditions
 *      b. Math.max() method
 *      c. Temporary variable
 * 3. Display the results.
 *
 * TIME COMPLEXITY:
 * All three approaches: O(1)
 *
 * SPACE COMPLEXITY:
 * All three approaches: O(1)
 *
 * SAMPLE INPUT:
 * 12
 * 23
 * 25
 *
 * SAMPLE OUTPUT:
 * Approach 1 - Using if-else:
 * Largest number is: 25
 *
 * Approach 2 - Using Math.max():
 * Largest number is: 25
 *
 * Approach 3 - Using temporary variable:
 * Largest number is: 25
 *
 * TEST CASES:
 *
 * Input: 30, 20, 40
 * Output: 40
 *
 * Input: 10, 10, 10
 * Output: 10
 *
 * Input: -10, -20, -5
 * Output: -5
 *
 * Input: 100, 100, 50
 * Output: 100
 */

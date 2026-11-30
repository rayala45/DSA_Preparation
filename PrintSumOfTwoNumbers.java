
import java.util.Scanner;

public class PrintSumOfTwoNumbers {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // Read two numbers from the user
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Calculate the sum
        int sum = num1 + num2;

        // Display the result
        System.out.println("Sum of " + num1 + " and " + num2 + " is: " + sum);

        // Close Scanner
        sc.close();
    }
}

//flow of the program
//getting the num1 and num2 from the User
//printing the sum of the two numbers 
//printing the output
/*sample output
    Enter first number: 12
    Enter second number: 23
    Sum of 12 and 23 is: 35
 */

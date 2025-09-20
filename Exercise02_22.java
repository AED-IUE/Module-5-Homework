 /* This program displays the solution to the following exercise:
       
   
    2.22 (Financial application: monetary units)
     Rewrite "listing" 2.10, ComputeChange.java, to fix the possible loss of accuracy
      when converting a double value to an int value. Enter the input as an integer 
      whose last two digits represent the cents. For example, the input 1156 represents
       11 dollars and 56 cents.
   
       "Suppose you want to develop a program that changes a given amount of money into
        smaller monetary units. The program lets the user enter an amount as a double 
        value representing a total in dollars and cents, and outputs a report listing 
        the monetary equivalent in the maximum number of dollars, quarters, dimes, 
        nickels, and pennies, in this order, to result in the minimum number of coins."

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise02_22 {
  
    public static void main(String[] args) {
    
      // Create a Scanner
      Scanner input = new Scanner(System.in);

      // Recieve the amount
        System.out.print("Enter an amount in integer form, for example 1156 for 11 doillars and 56 cents: ");
        int amount = input.nextInt();

        int remainingAmount = amount;

      // Find the number of one dollars
        int numberOfOneDollars = remainingAmount / 100;
        remainingAmount = remainingAmount % 100;

        // Find the number of quarters in the remaining amount
        int numberOfQuarters = remainingAmount / 25;
        remainingAmount = remainingAmount % 25;

        // Find the number of dimes in the remaining amount
        int numberOfDimes = remainingAmount / 10;
        remainingAmount = remainingAmount % 10;

        // Find the number of nickels in the remaining amount
        int numberOfNickels = remainingAmount / 5;
        remainingAmount = remainingAmount % 5;

        // Find the number of pennies in the remaining amount
        int numberOfPennies = remainingAmount;

        // Display results
        System.out.println("Your amount " + amount + " consists of");
        System.out.println("    " + numberOfOneDollars + " dollar(s)");
        System.out.println("    " + numberOfQuarters + " quarter(s) ");
        System.out.println("    " + numberOfDimes + " dime(s)");
        System.out.println("    " + numberOfNickels + " nickel(s)");
        System.out.println("    " + numberOfPennies + " penny/pennies");
             

      //Close scanner (Not in textbook but good practice)
        input.close();       
    
    }
}     
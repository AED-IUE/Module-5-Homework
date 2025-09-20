 /* This program displays the solution to the following exercise:
       
   
    2.20 (Financial application: calculate interest)
      If you know the balance and the annual percentage interest rate, you can compute 
        the interest on the next monthly payment using the following formula:
          interest = balance × (annualInterestRate/1200)

       Write a program that reads the balance and the annual percentage interest rate and
        displays the interest for the next month.

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise02_20 {
  
    public static void main(String[] args) {
        // Create a Scanner
      Scanner input = new Scanner(System.in);

      //Enter annual interest rate 
      System.out.print("Enter annual interest rate, e.g., 4.25: ");
      double annualInterestRate = input.nextDouble();

      // Obtain monthly interest rate
      double monthlyInterestRate = annualInterestRate / 1200;

     

      //Enter loan balance
      System.out.print("Enter loan balance, e.g., 1200: ");
      double loanAmount = input.nextDouble();

      //Calculate interest
      double interest = loanAmount * monthlyInterestRate;

      //Display results
      System.out.println("The interest is $" + (int)(interest * 100) / 100.0); // 

      //Close scanner (Not in textbook but good practice)
        input.close();       
    
    }
}     
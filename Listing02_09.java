 /* This program displays the solution to the following exercise:
       
   
    Listing 2.9(ComputeLoan.java)
       Promt the user for three inputs: annual interest rate, number of years, loan amount. 
       Then display the monthly payment and total payment, rounded to two decimal places.
      
       Page 156 gives us two formulas to use:
         monthlyPayment = loanAmount * monthlyInterestRate / (1 - (1 / Math.pow(1 + monthlyInterestRate, numberOfYears * 12)))

         totalPayment = monthlyPayment * numberOfYears * 12
    

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Listing02_09 {
  
    public static void main(String[] args) {
        // Create a Scanner
      Scanner input = new Scanner(System.in);

      //Enter annual interest rate 
      System.out.print("Enter annual interest rate, e.g., 7.25: ");
      double annualInterestRate = input.nextDouble();

      // Obtain monthly interest rate
      double monthlyInterestRate = annualInterestRate / 1200;

      //Enter number of years
      System.out.print("Enter number of years as an integer, e.g., 5: ");
      int numberOfYears = input.nextInt();

      //Enter loan amount
      System.out.print("Enter loan amount, e.g., 120000.95: ");
      double loanAmount = input.nextDouble();

      //Calculate payment
      double monthlyPayment = loanAmount * monthlyInterestRate / (1 - (1 / Math.pow(1 + monthlyInterestRate, numberOfYears * 12)));

      double totalPayment = monthlyPayment * numberOfYears * 12;

      //Display results
      System.out.println("The monthly payment is $" + (int)(monthlyPayment * 100) / 100.0);
      System.out.println("The total payment is $" + (int)(totalPayment * 100) / 100.0);

      //Close scanner (Not in textbook but good practice)
        input.close();       
    
    }
}     
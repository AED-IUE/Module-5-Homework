 /* This program displays the solution to the following exercise:
       
   
    Listing 2.6(Convert Fahrenheit to Celsius)
      "2.6 gives a program that converts a Fahrenheit degree to Celsius using the
      formula Celsius = (5/9 ) (Fahrenheit − 32).

    "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Listing02_06 {
  
    public static void main(String[] args) {

      Scanner input = new Scanner(System.in);
       
      System.out.print("Enter a degree in Fahrenheit: ");
      double fahrenheit = input.nextDouble();

      // Convert Fahrenheit to Celsius with the formula given above
      double celsius = (5.0 / 9) * (fahrenheit - 32);
      System.out.println("Fahrenheit "+ fahrenheit +" is " + celsius + " in Celsius");
       
    }
}     
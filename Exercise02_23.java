 /* This program displays the solution to the following exercise:
       
   
    *2.23 (Cost of driving)
      Write a program that prompts the user to enter the distance to drive, the 
      fuel efficiency of the car in miles per gallon, and the price per gallon 
      then displays the cost of the trip.


     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise02_23 {
  
    public static void main(String[] args) {
        // Create a Scanner
      Scanner input = new Scanner(System.in);

      //Enter annual interest rate 
      System.out.print("Enter the driving distance in miles, eg 27.5: ");
      double tripDistance = input.nextDouble();

      //Enter Fuel efficiency
      System.out.print("Enter fuel efficiency in miles per gallon, eg 30.5: ");
      double fuelEfficiency = input.nextDouble();

      //Enter price per gallon
      System.out.print("Enter price per gallon, eg 4.75: ");
      double pricePerGallon = input.nextDouble();

      //Calculate cost of trip
      double costOfTrip = (tripDistance / fuelEfficiency) * pricePerGallon;

      //Display results
        System.out.println("The cost of driving is $" + (int)(costOfTrip * 100) / 100.0);

     

      //Close scanner (Not in textbook but good practice)
        input.close();       
    
    }
}     
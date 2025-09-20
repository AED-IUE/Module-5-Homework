 /* This program displays the solution to the following exercise:
       
   
    Listing 2.7(ShowCurrentTime.java)
      2.7 gives current time in GMT


     --Written by Adrian Daniel with some autofill on VS Code--
   */

  
   

   public class Listing02_07 {
  
    public static void main(String[] args) {
        // Obtain the total milliseconds since midnight, Jan 1, 1970
        long totalMilliseconds = System.currentTimeMillis();
    
        // Obtain the total seconds since midnight, Jan 1, 1970
        long totalSeconds = totalMilliseconds / 1000;
    
        // Compute the current second in the minute in the hour
        long currentSecond = totalSeconds % 60;
    
        // Obtain the total minutes
        long totalMinutes = totalSeconds / 60;
    
        // Compute the current minute in the hour
        long currentMinute = totalMinutes % 60;
    
        // Obtain the total hours
        long totalHours = totalMinutes / 60;
    
        // Compute the current hour
        long currentHour = totalHours % 24;
    
        // Display results
        System.out.println("Current time is " + currentHour + ":" + currentMinute + ":" + currentSecond + " GMT");
       
     
       
    }
}     
/* 
Vivan Joshi
ICS3
Interactive 3 Assignment
Feb.19, 2026 at 3:00pm

This Project will be a vacation planner (by car), to lay out a few travelling details that some may have overlooked. Uses
10 variables, lots of scanner inputs and a final print statement for the planer
*/
import java.util.Scanner;

public class First_Project{
    public static void main(String[]args){
        
        
        Scanner kb = new Scanner(System.in); // initializes scanner
        String d_name, destination, transport;//string variables
        double distance, travel_time, new_travel_time, car_speed, litres; //double variables
        int s_stops, l_stops; //integer variables
        
        System.out.println("What is the Drivers/Pilots name (words)? "); 
        d_name = kb.nextLine(); //d_name is the variable to store the driver's name
        
        System.out.println("Where are ya'll travelling to (words)? ");
        destination = kb.nextLine(); 
        
        //Used to find speed
        System.out.println("How far is " + destination + " from where you'll leave (kms)? "); 
        distance = kb.nextDouble(); //variable to store distance from where you left to location
        
        //also used to find speed
        System.out.println("How long will it take to reach " + destination + " (hrs)? "); 
        travel_time = kb.nextDouble(); // stores amount of time it takes to reach location
        
        //helps calculate realistic time
        System.out.printf("How many short stops do you make on your way to " + destination + "? (integer) "); 
        s_stops = kb.nextInt(); // stores short stops
        System.out.printf("How many long stops do you make on your way to " + destination + "? (integer) "); 
        l_stops = kb.nextInt(); //stores long stops
        
        //speed can help calculate usage of gas
        System.out.printf("How many litres of gas do you initially have (rounded integer)? "); 
        litres = kb.nextInt(); // stores initial amount of gas
        
       
        car_speed = distance/travel_time; //standardized speed calculation
        new_travel_time = travel_time + (s_stops*0.16) + (l_stops*0.75); /*avergage time for short stops are 10 minutes (10 minutes = 0.16 in numeracy), whilst average time for 
        long stops are 45 minutes (45 minutes = 0.75 in numeracy). Updating travel time variable with these factors*/
        litres = distance/12.78; //formula to find gas used per trip; 12.78 kilometers per litre is the average kpl of a car
        
        /*Final print statement*/ System.out.println("Basic Travel Planner:\n\nDriver Name: " + d_name + "\nDestination: " + destination + "\n\nIf you will be going to " + destination + " that will take " + distance + "km and " + travel_time + " hours, then you will be going at a speed of " + car_speed + "km/h and will need to use " + litres + " litres of gas to reach there. Additionally, if you were to make " + s_stops + " small stops (ie. gas or washroom) and " + l_stops + " long stops (lunch), then your new travel time would be " + new_travel_time + " hours! Enjoy your trip!");
    }
}
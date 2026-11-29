package Random;
import A.*;

public class Holiday {
    public static void main(String[] args) {
           System.out.println(printTripDetails());
        }
    public static String printTripDetails(){
        // TODO : Write you logic here to return trip details
        
        Trip trip_1 = new Trip();
            trip_1.location = "Eiffel Tower";
            trip_1.noOfPlannedDays = 2;
            
        Trip trip_2 = new Trip();
            trip_2.location = "Notre Dame Cathedral";
            trip_2.noOfPlannedDays = 1;
            
        Trip trip_3 = new Trip();
            trip_3.location = "Louvre Museum";
            trip_3.noOfPlannedDays = 5;
            return trip_1.tripDetails() + "\n" + trip_2.tripDetails() + "\n" + trip_3.tripDetails();
        }
    }
    

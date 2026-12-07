/*/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
* Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
*/
package smartbooking;

import java.util.Scanner;

/**
 *
 * @author Razan'
 */
public class HotelBooking implements Booking {
    private String name;
    private int numberOfNights;
    
    public HotelBooking(String name, int numberOfNights) {
        this.name = name;
        this.numberOfNights = numberOfNights;
    }
    
    public HotelBooking() {
      
    }
    /*Setters and Getters*/
    public void setName (String name) {
        this.name = name;
    }
    public void setumberOfNights (int numberOfNights) {
        this.numberOfNights = numberOfNights;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getnumberOfNights () {
        return this.numberOfNights;
    }
    
    @Override
    public void enterDetails(Scanner input) {
        System.out.println("Enter Your Name: ");
        name = input.nextLine();
        
        System.out.println("Enter how many nights you are stying: ");
        numberOfNights = input.nextInt();
        
        
    
    }
    
    @Override
    public void confirmBooking() {
    System.out.println("Hotel Booking Confirmed");
    System.out.println("Name: " + name );
    System.out.println("You are stying for: " + numberOfNights );
    
}
    
}
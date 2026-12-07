/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package smartbooking;
import java.util.Arrays;
import java.util.Scanner;
/**
 *
 * @author Razan'
 */
public class SmartBooking {


   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Booking[] numOfBookings = new Booking[25];
        
        int bookingNumbers = 0;
        int choice;
        
        
        
        System.out.println("------------------------------------------");
        System.out.println("|   Welcome to our Booking System!   |");
        System.out.println("----------------------------------------");

        do {
            System.out.println(" Hello! what would you like to book?");
            System.out.println("1- Book a Hotel");
            System.out.println("2- Book a Flight");
            System.out.println("3- Book in the Cinema");
            System.out.println("4- Exit");
            
            while(!input.hasNextInt()) {
                System.out.println("Please enter a valid number");
                input.next();
            }
            
            choice = input.nextInt();
            input.nextLine();
            
            switch (choice) {
                case 1:
                    if(bookingNumbers < numOfBookings.length) {
                        HotelBooking room = new HotelBooking();
                        room.enterDetails(input);
                        bookingNumbers++;
    
                        room.confirmBooking();
                    } else {
                        System.out.println("Booking is full, Sorry");
                    }
                    break;
                case 2:
                     if(bookingNumbers < numOfBookings.length) {
                        HotelBooking room = new HotelBooking();
                        room.enterDetails(input);
                        bookingNumbers++;
    
                        room.confirmBooking();
                    } else {
                        System.out.println("Booking is full, Sorry");
                    }
                    break;
                case 3: 
                     if(bookingNumbers < numOfBookings.length) {
                        HotelBooking room = new HotelBooking();
                        room.enterDetails(input);
                        bookingNumbers++;
    
                        room.confirmBooking();
                    } else {
                        System.out.println("Booking is full, Sorry");
                    }
                    break;
                case 4: 
                    System.out.println("Exiting system.... thank you!");
                    break;
                default:
                    System.out.println("Invalid Option, please select between 1 to 5");
            }
            
        } while (choice != 4);
        
    }
  
}

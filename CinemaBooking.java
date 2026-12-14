package smartbooking;

import java.util.Scanner;



public class CinemaBooking implements Booking {
  
  private String customerName;
  private String movieName;
  private int numberOfTickets; 

  
  public CinemaBooking(String customerName, String movieName, int numberOfTickets){
    
    this.customerName = customerName;
    this.movieName = movieName;
    this.numberOfTickets = numberOfTickets;     
  }
  
  public CinemaBooking(){
  } 

  
  public void setCustomerName(String customerName){
    this.customerName = customerName;
  }
  public void setMovieName(String movieName){
    this.movieName = movieName;
  }
  public void setNumberOfTickets(int numberOfTickets){
    this.numberOfTickets = numberOfTickets;
  }
  
  public String getCustomerName( ){
    return this.customerName;
  }
  public String getMovieName( ){
    return this.movieName;
  }
  public int getNumberOfTickets( ){
    return this.numberOfTickets;
  }

  
  @Override 
  public void enterDetails(Scanner input){
    System.out.print("Enter customer name: ");
    customerName = input.nextLine();
    System.out.print("Enter movie name: ");
    movieName = input.nextLine();
    System.out.print("Enter number of tickets: ");
    numberOfTickets = input.nextInt();
  }
  
  @Override
  public void confirmBooking(){
    System.out.println("Cinema Booking Confirmed!");
    System.out.println("Customer: " + customerName);
    System.out.println("Movie: " + movieName);
    System.out.println("Number of tickets: " + numberOfTickets);
  }
}

package smartbooking;

import java.util.Scanner;

private class FlightBooking implements Booking{
  private String name;
  private String destination;


  public FlightBooking(String name, String destination){
    this.name = name;
    this.destination = destination;
  }

  public FlightBooking(){
  
  }


  public void setName(String name){
    this.name = name;
  }
  public void setDestination(String destination){
    this.destination = destination;
  }


  public String getName(){
    return this.name;
  }
  public String getDestination(){
    return this.destination;
  }


  @Override
  public void enterDetails(Scanner input){
    System.out.print("Enter customer name: ");
    name = input.nextLine();

    System.out.print("Enter your destination: ");
    destination = input.nextLine();
  }

  @Override
  public void confirmBooking(){
    System.out.println("Flight Booking Confirmed!");
    System.out.println("Name: " + name);
    System.out.println("Destination: " + destination);
  }
}

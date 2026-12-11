package com.ridehailing.app;
import com.ridehailing.model.common.*; import com.ridehailing.model.user.*; import com.ridehailing.model.vehicle.*; import com.ridehailing.model.ride.*; import com.ridehailing.service.*; import com.ridehailing.notification.*; import com.ridehailing.check.SelfCheck;
public class Main { public static void main(String[] args){
 System.out.println("=== CHENNAI RIDE APP ===");
 Customer customer=new Customer("CUS-1001","Arun","+91 98401 23456",ChennaiPlaces.EGMORE);
 Captain captain=new Captain("CAP-2001","Kumar","+91 98402 34567",ChennaiPlaces.EGMORE,new CabEconomy("TN-01-AB-1234","Maruti Swift"));
 RideService service=new RideService(); service.addNotifier(new ConsoleNotifier());
 Ride ride=service.book(customer,captain,ChennaiPlaces.EGMORE,ChennaiPlaces.T_NAGAR,20);
 System.out.println(ride); ride.start(); System.out.println("Ride started."); ride.complete();
 System.out.println("Ride completed: "+ride);
 System.out.println("\n--- SELF CHECK ---"); SelfCheck.run();
} }

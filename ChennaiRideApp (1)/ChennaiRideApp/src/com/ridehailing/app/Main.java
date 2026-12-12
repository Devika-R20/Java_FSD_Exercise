
package com.ridehailing.app;

import com.ridehailing.model.common.ChennaiPlaces;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.user.Captain;
import com.ridehailing.model.user.Customer;
import com.ridehailing.model.vehicle.Auto;
import com.ridehailing.model.vehicle.Bike;
import com.ridehailing.model.vehicle.CabEconomy;
import com.ridehailing.notification.PushNotifier;
import com.ridehailing.notification.SmsNotifier;
import com.ridehailing.service.CaptainService;
import com.ridehailing.service.CustomerService;
import com.ridehailing.service.FareService;
import com.ridehailing.service.NotificationService;
import com.ridehailing.service.RideService;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       CHENNAI RIDE APPLICATION");
        System.out.println("======================================");

        // Create service objects
        CustomerService customerService = new CustomerService();
        CaptainService captainService = new CaptainService();

        RideService rideService = new RideService();
        FareService fareService = new FareService();


        NotificationService notificationService =
                new NotificationService();

        // Register notification channels
        notificationService.addNotifier(new PushNotifier());
        notificationService.addNotifier(new SmsNotifier());

        // Create customer
        Customer customer = new Customer(
                "CUS-1001",
                "Devika",
                "+91 98401 23456",
                ChennaiPlaces.EGMORE,
                "devika@upi"
        );

        customerService.registerCustomer(customer);

        // Create vehicles
        Bike bike = new Bike(
                "TN-01-AB-1234", "Honda Activa");

        Auto auto = new Auto(
                "TN-02-CD-2345", "Bajaj Auto");

        CabEconomy cab = new CabEconomy(
                "TN-03-EF-3456", "Maruti Swift");

        // Create captains
        Captain captain1 = new Captain(
                "CAP-2001",
                "Arun",
                "+91 98401 23457",
                ChennaiPlaces.T_NAGAR,
                bike
        );

        Captain captain2 = new Captain(
                "CAP-2002",
                "Kumar",
                "+91 98401 23458",
                ChennaiPlaces.KOYAMBEDU,
                auto
        );

        Captain captain3 = new Captain(
                "CAP-2003",
                "Ravi",
                "+91 98401 23459",
                ChennaiPlaces.AIRPORT,
                cab
        );

        captainService.registerCaptain(captain1);
        captainService.registerCaptain(captain2);
        captainService.registerCaptain(captain3);

        // Verify KYC and make captains available
        captainService.verifyKyc(captain1);
        captainService.verifyKyc(captain2);
        captainService.verifyKyc(captain3);

        captainService.goOnline(captain1);
        captainService.goOnline(captain2);
        captainService.goOnline(captain3);

        // Display customer
        System.out.println("\nCUSTOMER DETAILS");
        System.out.println("----------------");
        System.out.println("Name: " + customer.getName());
        System.out.println("ID: " + customer.getId());
        System.out.println("UPI: " + customer.getUpiId());

        // Display captains
        System.out.println("\nREGISTERED CAPTAINS");
        System.out.println("-------------------");

        for (Captain captain : captainService.getAllCaptains()) {
            System.out.println(
                    captain.getId() + " | "
                    + captain.getName() + " | "
                    + captain.getStatus() + " | "
                    + captain.getVehicle().getType()
            );
        }

        // Calculate sample fare
        Money estimatedFare = fareService.calculateFare(
                cab,
                10.0,
                25
        );

        System.out.println("\nSAMPLE FARE");
        System.out.println("-----------");
        System.out.println("Vehicle: " + cab.getType());
        System.out.println("Distance: 10 km");
        System.out.println("Duration: 25 minutes");
        System.out.println("Estimated Fare: " + estimatedFare);

        // Wallet top-up
        customerService.topUpWallet(
                customer,
                Money.of(500)
        );

        System.out.println("\nCUSTOMER WALLET");
        System.out.println("---------------");
        System.out.println("Balance: " + customer.getWalletBalance());

        // Use RideService
        System.out.println("\nRIDE DETAILS");
        System.out.println("------------");
        System.out.println(
                "Total Rides: " + rideService.getTotalRides()
        );

        // Notification example
        System.out.println("\nNOTIFICATION TEST");
        System.out.println("-----------------");

        notificationService.notifyAllChannels(
                customer.getPhone(),
                "Welcome to Chennai Ride!",
                "CAPTAIN_ASSIGNED"
        );

        System.out.println("\nAPPLICATION INITIALIZATION COMPLETE");
        System.out.println("======================================");
    }
}

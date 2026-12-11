
package com.ridehailing.app;

import com.ridehailing.model.common.ChennaiPlaces;
import com.ridehailing.model.user.Captain;
import com.ridehailing.model.user.Customer;
import com.ridehailing.model.vehicle.Auto;
import com.ridehailing.model.vehicle.Bike;
import com.ridehailing.model.vehicle.CabEconomy;
import com.ridehailing.model.vehicle.CabPremium;
import com.ridehailing.service.CaptainService;
import com.ridehailing.service.CustomerService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChennaiWorld {

    private final CustomerService customerService;
    private final CaptainService captainService;

    private final List<Customer> customers;
    private final List<Captain> captains;

    public ChennaiWorld() {

        customerService = new CustomerService();
        captainService = new CaptainService();

        customers = new ArrayList<>();
        captains = new ArrayList<>();

        createCustomers();
        createCaptains();
    }

    private void createCustomers() {

        Customer customer1 = new Customer(
                "CUS-1001",
                "Devika",
                "+91 98401 23456",
                ChennaiPlaces.EGMORE,
                "devika@upi"
        );

        Customer customer2 = new Customer(
                "CUS-1002",
                "Priya",
                "+91 98401 23457",
                ChennaiPlaces.T_NAGAR,
                "priya@upi"
        );

        Customer customer3 = new Customer(
                "CUS-1003",
                "Arun",
                "+91 98401 23458",
                ChennaiPlaces.KOYAMBEDU,
                "arun@upi"
        );

        Customer customer4 = new Customer(
                "CUS-1004",
                "Karthik",
                "+91 98401 23459",
                ChennaiPlaces.AIRPORT,
                "karthik@upi"
        );

        customers.add(customer1);
        customers.add(customer2);
        customers.add(customer3);
        customers.add(customer4);

        for (Customer customer : customers) {
            customerService.registerCustomer(customer);
        }
    }

    private void createCaptains() {

        Captain captain1 = new Captain(
                "CAP-2001",
                "Ravi",
                "+91 98401 23460",
                ChennaiPlaces.EGMORE,
                new Bike("TN-01-AB-1234", "Honda Activa")
        );

        Captain captain2 = new Captain(
                "CAP-2002",
                "Kumar",
                "+91 98401 23461",
                ChennaiPlaces.T_NAGAR,
                new Bike("TN-02-CD-2345", "TVS Jupiter")
        );

        Captain captain3 = new Captain(
                "CAP-2003",
                "Suresh",
                "+91 98401 23462",
                ChennaiPlaces.KOYAMBEDU,
                new Auto("TN-03-EF-3456", "Bajaj Auto")
        );

        Captain captain4 = new Captain(
                "CAP-2004",
                "Mani",
                "+91 98401 23463",
                ChennaiPlaces.AIRPORT,
                new Auto("TN-04-GH-4567", "Piaggio Auto")
        );

        Captain captain5 = new Captain(
                "CAP-2005",
                "Vijay",
                "+91 98401 23464",
                ChennaiPlaces.TAMBARAM,
                new CabEconomy("TN-05-IJ-5678", "Maruti Swift")
        );

        Captain captain6 = new Captain(
                "CAP-2006",
                "Ajith",
                "+91 98401 23465",
                ChennaiPlaces.PERUNGUDI,
                new CabEconomy("TN-06-KL-6789", "Hyundai Aura")
        );

        Captain captain7 = new Captain(
                "CAP-2007",
                "Prakash",
                "+91 98401 23466",
                ChennaiPlaces.SHOLINGANALLUR,
                new CabPremium("TN-07-MN-7890", "Toyota Innova")
        );

        Captain captain8 = new Captain(
                "CAP-2008",
                "Dinesh",
                "+91 98401 23467",
                ChennaiPlaces.CHROMEPET,
                new CabPremium("TN-08-PQ-8901", "Kia Carens")
        );

        captains.add(captain1);
        captains.add(captain2);
        captains.add(captain3);
        captains.add(captain4);
        captains.add(captain5);
        captains.add(captain6);
        captains.add(captain7);
        captains.add(captain8);

        for (Captain captain : captains) {
            captainService.registerCaptain(captain);
        }

        // Verify KYC and make captains available.
        for (Captain captain : captains) {
            captainService.verifyKyc(captain);
            captainService.goOnline(captain);
        }
    }

    public CustomerService getCustomerService() {
        return customerService;
    }

    public CaptainService getCaptainService() {
        return captainService;
    }

    public List<Customer> getCustomers() {
        return Collections.unmodifiableList(customers);
    }

    public List<Captain> getCaptains() {
        return Collections.unmodifiableList(captains);
    }

    public void displayWorld() {

        System.out.println("\n========== CHENNAI WORLD ==========");

        System.out.println("\nCUSTOMERS");

        for (Customer customer : customers) {
            System.out.println(
                    customer.getId() + " - "
                    + customer.getName()
            );
        }

        System.out.println("\nCAPTAINS");

        for (Captain captain : captains) {
            System.out.println(
                    captain.getId() + " - "
                    + captain.getName() + " - "
                    + captain.getVehicle().getType()
                    + " - " + captain.getStatus()
            );
        }

        System.out.println("\nTotal customers: " + customers.size());
        System.out.println("Total captains: " + captains.size());

        System.out.println("===================================");
    }
}

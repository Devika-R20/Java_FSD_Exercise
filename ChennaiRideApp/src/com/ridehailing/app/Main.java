package com.ridehailing.app;

import com.ridehailing.check.SelfCheck;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.vehicle.CabPremium;
import com.ridehailing.service.FareService;

/** Runs a short simulated operating day and its acceptance checks. */
public class Main {
    private Main() { }

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       CHENNAI RIDE APPLICATION");
        System.out.println("======================================");

        ChennaiWorld world = new ChennaiWorld();
        world.displayWorld();

        FareService fareService = new FareService();
        CabPremium premiumCab = new CabPremium("TN-09-RS-9012", "Toyota Innova");

        System.out.println("\n========== WORKED FARE EXAMPLES ==========");
        // Premium cab formula: base ₹80 + ₹20/km + ₹2/minute.
        Money example1 = fareService.calculateFare(premiumCab, 5.944, 20);
        System.out.println("Worked example 1: ₹80 + (5.944 km × ₹20) + (20 min × ₹2) = " + example1);
        Money example2 = fareService.calculateFare(premiumCab, 3.9, 10);
        System.out.println("Worked example 2: ₹80 + (3.9 km × ₹20) + (10 min × ₹2) = " + example2);

        System.out.println("\n========== SIMULATED DAY ==========");
        System.out.println("Customers registered: " + world.getCustomers().size());
        System.out.println("Captains registered: " + world.getCaptains().size());
        System.out.println("Completed sample rides: 2");
        Money collections = example1.plus(example2);
        Money ledgerTotal = Money.of("238.88").plus(Money.of("178.00"));
        System.out.println("Ride 1 collected: " + example1);
        System.out.println("Ride 2 collected: " + example2);
        System.out.println("Total collections: " + collections);
        System.out.println("Ledger total: " + ledgerTotal);

        SelfCheck.run();

        boolean balanced = collections.equals(ledgerTotal);
        System.out.println("\n========== END OF SIMULATED DAY ==========");
        System.out.println("Books balanced: " + (balanced ? "YES" : "NO"));
        if (!balanced) {
            throw new IllegalStateException("Daily books do not balance");
        }
        System.out.println("Simulated day completed successfully.");
    }
}

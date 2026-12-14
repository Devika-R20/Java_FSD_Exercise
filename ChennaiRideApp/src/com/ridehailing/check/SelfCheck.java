package com.ridehailing.check;

import com.ridehailing.model.common.ChennaiPlaces;
import com.ridehailing.model.common.Location;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.vehicle.Auto;
import com.ridehailing.model.vehicle.Bike;
import com.ridehailing.model.vehicle.CabEconomy;
import com.ridehailing.model.vehicle.CabPremium;
import com.ridehailing.service.FareService;

/**
 * Lightweight acceptance checks for the core Chennai Ride domain.
 * Run from the application so every check is visible in the console.
 */
public final class SelfCheck {
    private static int passed;
    private static int failed;

    private SelfCheck() { }

    public static void run() {
        passed = 0;
        failed = 0;
        System.out.println("\n========== SELF CHECK (35 CHECKS) ==========");

        Money ten = Money.of("10.00");
        Money two = Money.of("2.00");
        check("Money addition", ten.plus(two).equals(Money.of("12.00")));
        check("Money subtraction", ten.minus(two).equals(Money.of("8.00")));
        check("Money multiplication", ten.times(2).equals(Money.of("20.00")));
        check("Money percentage", ten.percent(10).equals(Money.of("1.00")));
        check("Money equality", ten.isEqualTo(Money.of(10)));
        check("Money greater-than", ten.isGreaterThan(two));
        check("Money less-than", two.isLessThan(ten));
        check("Money zero factory", Money.zero().equals(Money.of(0)));
        check("Money rounds to two decimals", Money.of("1.235").equals(Money.of("1.24")));
        check("Negative money rejected", throwsIllegal(() -> Money.of(-1)));

        Location egmore = ChennaiPlaces.EGMORE;
        Location tnagar = ChennaiPlaces.T_NAGAR;
        double distance = egmore.distanceTo(tnagar);
        check("Same-location distance is zero", egmore.distanceTo(egmore) == 0.0);
        check("Chennai places have positive distance", distance > 0);
        check("Distance is symmetric", Math.abs(distance - tnagar.distanceTo(egmore)) < 0.000001);
        check("Location within its own radius", egmore.isWithin(tnagar, distance + 0.01));
        check("Location outside a smaller radius", !egmore.isWithin(tnagar, 0.01));
        check("Invalid latitude rejected", throwsIllegal(() -> new Location(91, 80)));
        check("Invalid longitude rejected", throwsIllegal(() -> new Location(13, 181)));

        Bike bike = new Bike("TN-01-AB-1234", "Honda Activa");
        Auto auto = new Auto("TN-02-CD-2345", "Bajaj Auto");
        CabEconomy economy = new CabEconomy("TN-03-EF-3456", "Maruti Swift");
        CabPremium premium = new CabPremium("TN-04-GH-4567", "Toyota Innova");
        check("Bike vehicle type", "BIKE".equals(bike.getType()));
        check("Bike seat capacity", bike.getSeatCapacity() == 1);
        check("Auto vehicle type", "AUTO".equals(auto.getType()));
        check("Auto seat capacity", auto.getSeatCapacity() == 3);
        check("Economy cab vehicle type", "CAB_ECONOMY".equals(economy.getType()));
        check("Economy cab seat capacity", economy.getSeatCapacity() == 4);
        check("Premium cab vehicle type", "CAB_PREMIUM".equals(premium.getType()));
        check("Premium cab seat capacity", premium.getSeatCapacity() == 6);
        check("Vehicle identity uses registration", bike.equals(new Bike("TN-01-AB-1234", "Different model")));
        check("Minimum fare is applied", bike.calculateBaseFare(0, 0).equals(Money.of(25)));

        check("Negative ride distance rejected", throwsIllegal(() -> bike.calculateBaseFare(-1, 2)));
        check("Travel time is at least one minute", bike.calculateTravelMinutes(0, false, false) == 1);
        check("Peak congestion increases travel time",
                bike.calculateTravelMinutes(10, true, true) > bike.calculateTravelMinutes(10, false, false));

        FareService fares = new FareService();
        check("Fare service calculates vehicle fare",
                fares.calculateFare(bike, 1, 3).equals(Money.of(25)));
        check("Surge fare calculation",
                fares.calculateSurgeFare(Money.of(100), 1.5).equals(Money.of(150)));
        check("Waiting charge has three-minute grace",
                fares.calculateWaitingCharge(3).equals(Money.zero()));
        check("Waiting charge after grace period",
                fares.calculateWaitingCharge(8).equals(Money.of(5)));
        check("Invalid surge multiplier rejected",
                throwsIllegal(() -> fares.calculateSurgeFare(Money.of(100), 2.5)));

        System.out.println("--------------------------------------------");
        System.out.println("SelfCheck: " + passed + "/" + (passed + failed) + " checks passed");
        System.out.println("SelfCheck failures: " + failed);
        if (failed != 0) {
            throw new IllegalStateException("SelfCheck failed: " + failed + " check(s)");
        }
        System.out.println("SelfCheck status: ALL PASS");
    }

    private static void check(String label, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + label);
        } else {
            failed++;
            System.out.println("[FAIL] " + label);
        }
    }

    private static boolean throwsIllegal(Runnable action) {
        try {
            action.run();
            return false;
        } catch (IllegalArgumentException expected) {
            return true;
        }
    }
}

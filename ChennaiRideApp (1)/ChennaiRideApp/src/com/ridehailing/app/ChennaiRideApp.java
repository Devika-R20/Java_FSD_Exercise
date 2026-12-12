
package com.ridehailing.app;

public class ChennaiRideApp {

    @SuppressWarnings("CallToPrintStackTrace")
    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       CHENNAI RIDE APPLICATION");
        System.out.println("======================================");

        try {
            // Create the Chennai sample environment.
            ChennaiWorld world = new ChennaiWorld();

            // Display registered customers and captains.
            world.displayWorld();

            System.out.println("\nApplication started successfully!");

        } catch (Exception exception) {

            System.out.println("\nApplication startup failed!");
            System.out.println("Reason: " + exception.getMessage());

            exception.printStackTrace();
        }
    }
}

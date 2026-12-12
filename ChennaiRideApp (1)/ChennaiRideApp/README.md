# Chennai Ride App — Core Java 17

A console-based OOP learning project. No Spring Boot, database, Maven, or third-party libraries are required.

## Folder order

1. `model/common` — Money, Location, ChennaiPlaces, ServiceArea
2. `model/vehicle` — Vehicle, Bike, Auto, Cab, CabEconomy, CabPremium, VehicleType
3. `model/user` — User, Customer, Captain, CaptainStatus
4. `model/ride` — Ride, RideRequest, RideStatus, FareEstimate, FareReceipt
5. `model/payment` — Payable, CashPayment, UpiPayment, WalletPayment, PaymentStatus
6. `notification` — Notifier, PushNotifier, SmsNotifier, NotificationLog, RideEvent
7. `time` — SimulatedClock
8. `exception` — RideHailingException and checked subclasses
9. `service` — RideService, MatchingService, FareService, PaymentService, EarningsService, RatingService, CaptainService, CustomerService
10. `check` — SelfCheck
11. `app` — `ChennaiRideApp` launcher, `Main` demo, and `ChennaiWorld` seed data

## Run on Windows / VS Code

1. Extract the ZIP.
2. VS Code → File → Open Folder → select `ChennaiRideApp`.
3. Terminal → New Terminal.
4. Run `java -version` and `javac -version` (JDK 17+).
5. Run `./build.bat` in PowerShell.

Manual build:

```powershell
New-Item -ItemType Directory -Force out
javac --release 17 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out com.ridehailing.app.Main
```

## OOP map

- Encapsulation: private fields and validation in domain classes.
- Abstraction: abstract `User`, `Vehicle`, and `Cab`.
- Inheritance: Customer/Captain extend User; Bike/Auto extend Vehicle; Cab variants extend Cab.
- Polymorphism: fare rates are overridden by vehicle subclasses; `Payable` and `Notifier` have multiple implementations.
- Immutability: `Money`, `Location`, and fare records.
- Enums: vehicle types, ride statuses, captain statuses, and ride events.

## Important scope note

This is an ordered, compilable educational project scaffold with a working sample ride flow and basic service classes. It does **not** claim to implement every advanced rule from a larger ride-hailing assignment (such as complete OTP lifecycle, full cancellation/no-show rules, surge-demand simulation, all payment retry cases, or 25+ acceptance tests). Treat those as features to implement and verify before final submission. Understand and be ready to explain your code.

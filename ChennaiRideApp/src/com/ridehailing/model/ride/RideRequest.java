package com.ridehailing.model.ride;
import com.ridehailing.model.common.Location; import com.ridehailing.model.user.Customer; import com.ridehailing.model.vehicle.VehicleType;
public record RideRequest(Customer customer,Location pickup,Location destination,VehicleType vehicleType,int passengers) { public RideRequest { if(customer==null||pickup==null||destination==null||vehicleType==null)throw new IllegalArgumentException("Ride request fields required"); if(!vehicleType.canCarry(passengers))throw new IllegalArgumentException("Passenger count exceeds vehicle capacity"); } }

package com.ridehailing.model.vehicle;
import com.ridehailing.model.common.Money;
public class Auto extends Vehicle {
 public Auto(String r,String m){super(r,m);} public Auto(String r,String m,String c){super(r,m,c);}
 @Override public VehicleType getType(){return VehicleType.AUTO;}
 @Override protected Money getBaseFare(){return Money.of(25);}
 @Override protected Money getPerKmRate(){return Money.of(11);}
 @Override protected Money getPerMinuteRate(){return Money.of(1);}
 @Override protected Money getMinimumFare(){return Money.of(35);}
 @Override public int getSeatCapacity(){return 3;}
 @Override public double getAverageSpeedKmph(){return 30;}
 @Override public double getPeakSpeedKmph(){return 22;}
}

package com.ridehailing.model.vehicle;
import com.ridehailing.model.common.Money;
public class CabEconomy extends Cab {
 public CabEconomy(String r,String m){super(r,m);} public CabEconomy(String r,String m,String c){super(r,m,c);}
 @Override public VehicleType getType(){return VehicleType.CAB_ECONOMY;}
 @Override protected Money getBaseFare(){return Money.of(50);}
 @Override protected Money getPerKmRate(){return Money.of(14);}
 @Override protected Money getPerMinuteRate(){return Money.of(1.5);}
 @Override protected Money getMinimumFare(){return Money.of(80);}
 @Override public int getSeatCapacity(){return 4;}
 @Override public double getAverageSpeedKmph(){return 40;}
 @Override public double getPeakSpeedKmph(){return 32;} public int getLuggageCapacity(){return 2;} 
}

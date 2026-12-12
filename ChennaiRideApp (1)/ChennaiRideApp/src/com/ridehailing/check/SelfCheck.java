package com.ridehailing.check;
import com.ridehailing.model.common.*; import com.ridehailing.model.vehicle.*;
public final class SelfCheck { private SelfCheck(){} public static void run(){int passed=0; if(Money.of("10.00").plus(Money.of("2")).equals(Money.of("12")))passed++; if(Math.abs(ChennaiPlaces.EGMORE.distanceTo(ChennaiPlaces.TAMBARAM))>1)passed++; if(new Bike("TN-01-AB-1234","Honda").calculateBaseFare(1,3).equals(Money.of(25)))passed++; System.out.println("SelfCheck: "+passed+"/3 checks passed"); if(passed!=3)throw new IllegalStateException("SelfCheck failed");} }

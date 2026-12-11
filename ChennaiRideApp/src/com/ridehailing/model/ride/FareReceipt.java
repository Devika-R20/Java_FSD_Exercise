package com.ridehailing.model.ride;
import com.ridehailing.model.common.Money;
public record FareReceipt(String rideId,Money fare,Money tax,Money total) {}

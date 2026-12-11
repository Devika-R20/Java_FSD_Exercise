package com.ridehailing.model.ride;
import com.ridehailing.model.common.Money;
public record FareEstimate(Money baseFare,double distanceKm,int estimatedMinutes,double surgeMultiplier,Money total) {}

package com.ridehailing.time;
import java.time.LocalDateTime;
public class TripClock { private LocalDateTime now; public TripClock(LocalDateTime start){now=start;} public LocalDateTime now(){return now;} public void advanceMinutes(long m){now=now.plusMinutes(m);} }

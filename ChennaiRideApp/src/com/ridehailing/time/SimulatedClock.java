package com.ridehailing.time;
import java.time.LocalDateTime;
public class SimulatedClock { private LocalDateTime current; public SimulatedClock(LocalDateTime start){current=start;} public LocalDateTime now(){return current;} public void advanceMinutes(long minutes){if(minutes<0)throw new IllegalArgumentException("Cannot move clock backwards");current=current.plusMinutes(minutes);} }

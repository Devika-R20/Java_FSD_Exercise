package com.ridehailing.model.common;
import java.math.*;
import java.util.Objects;
public final class Money implements Comparable<Money> {
 private final BigDecimal amount;
 private Money(BigDecimal a){ if(a.signum()<0) throw new IllegalArgumentException("Money cannot be negative"); amount=a.setScale(2,RoundingMode.HALF_UP); }
 public static Money of(double n){return new Money(BigDecimal.valueOf(n));}
 public static Money of(String n){return new Money(new BigDecimal(n));}
 public static Money zero(){return of(0);}
 public Money plus(Money m){return new Money(amount.add(m.amount));}
 public Money minus(Money m){return new Money(amount.subtract(m.amount));}
 public Money times(double n){return new Money(amount.multiply(BigDecimal.valueOf(n)));}
 public Money percent(int p){return times(p/100.0);}
 public boolean isGreaterThan(Money m){return compareTo(m)>0;}
 public boolean isLessThan(Money m){return compareTo(m)<0;}
 public BigDecimal value(){return amount;}
 public int compareTo(Money m){return amount.compareTo(m.amount);}
 public boolean equals(Object o){return o instanceof Money m && amount.equals(m.amount);}
 public int hashCode(){return Objects.hash(amount);}
 public String toString(){return "₹"+String.format("%,.2f",amount);}
}

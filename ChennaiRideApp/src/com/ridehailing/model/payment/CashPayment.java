package com.ridehailing.model.payment;
import com.ridehailing.model.common.Money;
public class CashPayment implements Payable { public boolean pay(Money amount){if(amount==null||amount.compareTo(Money.zero())<0)throw new IllegalArgumentException("Invalid amount");return true;} }

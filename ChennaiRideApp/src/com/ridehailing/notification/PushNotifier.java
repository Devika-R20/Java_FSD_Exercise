package com.ridehailing.notification;
public class PushNotifier implements Notifier { @Override public void send(String recipient,String message){System.out.println("[PUSH] "+recipient+": "+message);} }

package com.ridehailing.notification;
import java.util.*;
public class NotificationLog { private final List<String> entries=new ArrayList<>(); public void add(String s){entries.add(Objects.requireNonNull(s));} public List<String> getEntries(){return Collections.unmodifiableList(entries);} }

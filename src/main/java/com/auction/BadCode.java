package com.auction;
import java.util.*;
import java.nio.*;

public class BadCode {

  private int balance;

  public BadCode(int initialBalance) {
    this.balance = initialBalance;
  }

  public int deposit(int _amount){
    System.out.println("amount: " + _amount);
    int x=100;
    balance = balance + _amount;
    return balance;
  }

  public int withdraw(int amount) {
    balance = balance - amount;
    return balance;
  }

  public int getBalance() {
    return balance;
  }
}
package com.bank.model;

public class Account {
    private String accountNumber;
    private String name;
    private int age;
    private String address;
    private double balance;

    public Account(String accountNumber, String name, int age, String address) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.age = age;
        this.address = address;
        this.balance = 0.0;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getAddress() { return address; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}

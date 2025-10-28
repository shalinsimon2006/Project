package com.bank.service;

import com.bank.model.Account;
import com.bank.model.BST;
import com.bank.model.Graph;

import spark.Request;
import spark.Response;

public class BankService {

    private BST accounts = new BST();
    private Graph transactions = new Graph();
    private int accountCounter = 1;

    public String createAccount(Request req, Response res) {
        String name = req.queryParams("name");
        int age = Integer.parseInt(req.queryParams("age"));
        String address = req.queryParams("address");

        String accountNumber = String.format("100000000%02d", accountCounter++);
        Account account = new Account(accountNumber, name, age, address);
        accounts.insert(account);
        transactions.addVertex(accountNumber);

        return "Account created successfully! Account Number: " + accountNumber;
    }

    public String deposit(Request req, Response res) {
        String accNum = req.queryParams("accountNumber");
        double amount = Double.parseDouble(req.queryParams("amount"));
        Account account = accounts.search(accNum);
        if (account == null) return "Account not found!";
        account.setBalance(account.getBalance() + amount);
        return "Deposit successful! New balance: " + account.getBalance();
    }

    public String withdraw(Request req, Response res) {
        String accNum = req.queryParams("accountNumber");
        double amount = Double.parseDouble(req.queryParams("amount"));
        Account account = accounts.search(accNum);
        if (account == null) return "Account not found!";
        if (account.getBalance() < amount) return "Insufficient balance!";
        account.setBalance(account.getBalance() - amount);
        return "Withdrawal successful! New balance: " + account.getBalance();
    }

    public String transfer(Request req, Response res) {
        String fromAcc = req.queryParams("fromAccount");
        String toAcc = req.queryParams("toAccount");
        double amount = Double.parseDouble(req.queryParams("amount"));

        Account from = accounts.search(fromAcc);
        Account to = accounts.search(toAcc);
        if (from == null || to == null) return "One or both accounts not found!";
        if (from.getBalance() < amount) return "Insufficient balance in source account!";
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        transactions.addEdge(fromAcc, toAcc);
        return "Transfer successful!";
    }

    public String viewAccount(Request req, Response res) {
        String accNum = req.queryParams("accountNumber");
        Account account = accounts.search(accNum);
        if (account == null) return "Account not found!";
        return "Account Number: " + account.getAccountNumber() +
               "<br>Name: " + account.getName() +
               "<br>Age: " + account.getAge() +
               "<br>Address: " + account.getAddress() +
               "<br>Balance: " + account.getBalance();
    }

    public String showHistory(Request req, Response res) {
        String accNum = req.queryParams("accountNumber");
        if (!transactions.getNeighbors(accNum).isEmpty()) {
            return "Transactions from this account: " + transactions.getNeighbors(accNum);
        }
        return "No transactions for this account.";
    }
}

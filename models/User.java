
package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class User implements Serializable {
    private String name;
    private String id;
    private String password;
    private double balance;
    private double interest;
    private List<String> transactions = new ArrayList<>();

    public User(String name, String id, String password, double balance, double interest) {
        this.name = name;
        this.id = id;
        this.password = password;
        this.balance = balance;
        this.interest = interest;
    }

    public String getName() { return name; }
    public String getPassword() { return password; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public List<String> getTransactions() { return transactions; }

    public void addTransaction(String info) {
        transactions.add(info);
    }
}

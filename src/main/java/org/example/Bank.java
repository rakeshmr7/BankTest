package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Hello world!
 *
 */
public class Bank
{
    private Connection con;
    private int accountNo;

    public Connection getCon() {
        return con;
    }

    public void setCon(Connection con) {
        this.con = con;
    }

    private int balance;
    private String name;
    private String email;

    public Bank(int accountNo, int balance, String name, String email) {
        this.accountNo = accountNo;
        this.balance = balance;
        this.name = name;
        this.email = email;
    }

    public Bank() {
        try{
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/appdb",
                    "root",
                    "abcd@1234");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public int getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Bank{" +
                "accountNo=" + accountNo +
                ", balance=" + balance +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
    public void deposit(int amt){
        balance += amt;
    }
    public void withdraw(int amt){
        balance -= amt;
    }
}

package com.tka.jan6;

class BankAccount1 {
    String accountHolder;
    double balance;

    
    public BankAccount1(String accountHolder, double balance) {
        this.accountHolder = accountHolder; 
        this.balance = balance;
    }

    
    public void BankAccount(String accountHolder2, double balance2) {
		// TODO Auto-generated constructor stub
	}


	public void deposit(double balance) {
        this.balance = this.balance + balance;
        System.out.println("Deposited: " + balance);
    }

    public void showDetails() {
        System.out.println("Holder: " + this.accountHolder);
        System.out.println("Current Balance: $" + this.balance);
    }
}





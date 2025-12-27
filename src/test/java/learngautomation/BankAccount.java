package learngautomation;

import java.time.LocalDate;

public class BankAccount {
private int balance;
private int dailywithdraw;
private LocalDate lastwithdrawDate;
private int montlywithdrawCount=5;
public BankAccount(int initialBalance) {
	this.balance=initialBalance;
	this.dailywithdraw=0;
	this.lastwithdrawDate=LocalDate.now();
	this.montlywithdrawCount=0;
}
public void deposit(int amount) {
	if(amount<100) { throw new IllegalArgumentException("deposit can't be lesser than 100"); }
	balance+=amount;
}
public void withdraw(int amount) {
	LocalDate today=LocalDate.now();
	if(!today.equals(lastwithdrawDate)) {
		dailywithdraw=0;
		lastwithdrawDate=today;
	}
	if(dailywithdraw+amount>10000) {
		throw new IllegalArgumentException("daily withdrawal can't b e greater than 10000");
	}
	if(balance-amount<500) { 
		balance-=75;
	}
	montlywithdrawCount++;
	if (montlywithdrawCount > 5) {
		balance-=50;
		
	}
	if(amount>balance) { throw new IllegalArgumentException("withdrawal can't be greater than balance"); }
	balance-=amount;
	dailywithdraw+=amount;
}
public void yearlyDeduction() {
	balance-=125;
}
public void quarterlyInterest() {
	double interest=balance*0.025;
	balance+=interest;
}
public int getBalance() {
	return balance;
}
}

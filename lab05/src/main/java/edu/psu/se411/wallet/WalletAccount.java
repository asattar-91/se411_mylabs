package edu.psu.se411.wallet;

import edu.psu.se411.exceptions.InsufficientFundsException;

public class WalletAccount {
	double balance;
	public WalletAccount(double initialBalance) {
		this.balance = initialBalance;
	}
	
	public void withdraw(double amount) throws InsufficientFundsException {
		if (amount > balance) {
			throw new InsufficientFundsException("Insufficient funds: " + balance);
		}
		balance -= amount;
	}
    
}



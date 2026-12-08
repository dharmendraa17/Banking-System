package com.in.BankingSystem;

public class Customers {

	private int accountId;
	private String name;
	private String accountNo;
	private double balance;
	private String branchAddress;
	private AccountType account;
	private String hashPwd;

	public Customers(int accountId, String name, String accountNo, double balance, String branchAddress,
			AccountType account, String hashPwd) {
		super();
		this.accountId = accountId;
		if (name.length() >= 3) {
			this.name = name;
		} else {
			System.err.println("Invalid Name!");
		}
		if (accountNo.length() >= 3) {
			this.accountNo = accountNo;
		} else {
			System.err.println("Invalid account number!");
		}
		this.balance = balance;
		if (branchAddress.length() >= 3) {
			this.branchAddress = branchAddress;
			// System.out.println("branchhh");
		} else {
			System.err.println("Invalid Branch Address!");
		}
		this.account = account;

		this.hashPwd = hashPwd;

	}

	public int getAccountId() {
		return accountId;
	}

	public String getName() {
		return name;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public double getBalance() {
		return balance;
	}

	public String getBranchAddress() {
		return branchAddress;
	}

	public AccountType getAccount() {
		return account;
	}

	public String getHashPwd() {
		return hashPwd;
	}

	public void deposit(double amount) {
		if (amount <= 0) {
			System.out.println("Invalid amount! Amount must be greater than 0.");
			return;
		}

		this.balance += amount;

	}

	public void withdraw(double amount) {
		if (amount <= 0) {
			System.out.println("Invalid amount! Amount must be greater than 0.");
			return;
		}

		if (amount > balance) {
			System.out.println("Insufficient balance!");
			return;
		}

		this.balance -= amount;

	}

//	public String toString() {
//		return "AccountId=" + accountId + ", Name=" + name + ", AccountNo=" + accountNo + ", Balance=" + balance
//				+ ", Branch=" + branchAddress + ", account=" + account;
//	}

}

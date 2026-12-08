package com.in.BankingSystem;

import java.util.Scanner;

public class Bank {

	Customers customer[] = new Customers[50];
	int counter = 0;
	Scanner sc = new Scanner(System.in);

	// Admin Login

	final String adminUser = "Admin";
	final String adminPass = "Admin@123";

	// Default Customers
	public Bank() {
		loadStaticData();
	}
	// Load Static

	public void loadStaticData() {

		customer[0] = new Customers(0, "Suresh", "ACC100", 40000, "Bangalore", AccountType.SAVINGS,
				PasswordUtil.hashPassword("Suresh123"));

		customer[1] = new Customers(1, "Deepak", "ACC101", 35000, "Noida", AccountType.SAVINGS,
				PasswordUtil.hashPassword("Deepak123"));

		customer[2] = new Customers(2, "Kavita", "ACC102", 24000, "Agra", AccountType.CURRENT,
				PasswordUtil.hashPassword("Kavita123"));

		customer[3] = new Customers(3, "Manish", "ACC103", 26000, "Hyderabad", AccountType.SAVINGS,
				PasswordUtil.hashPassword("Manish123"));

		customer[4] = new Customers(4, "Ritika", "ACC104", 29000, "Ahmedabad", AccountType.CURRENT,
				PasswordUtil.hashPassword("Ritika123"));

		customer[5] = new Customers(5, "Neha", "ACC105", 17000, "Delhi", AccountType.SAVINGS,
				PasswordUtil.hashPassword("Neha1234"));

		customer[6] = new Customers(6, "Pooja", "ACC106", 21000, "Lucknow", AccountType.CURRENT,
				PasswordUtil.hashPassword("Pooja123A"));

		customer[7] = new Customers(7, "Karan", "ACC107", 19500, "Jaipur", AccountType.SAVINGS,
				PasswordUtil.hashPassword("Karan123A"));

		customer[8] = new Customers(8, "Arjun", "ACC108", 28000, "Mumbai", AccountType.CURRENT,
				PasswordUtil.hashPassword("Arjun123A"));

		customer[9] = new Customers(9, "Sneha", "ACC109", 16500, "Pune", AccountType.SAVINGS,
				PasswordUtil.hashPassword("Sneha123A"));

		customer[10] = new Customers(10, "Ravi", "ACC110", 14500, "Chennai", AccountType.CURRENT,
				PasswordUtil.hashPassword("Ravi1234A"));

		customer[11] = new Customers(11, "Meera", "ACC111", 32000, "Surat", AccountType.SAVINGS,
				PasswordUtil.hashPassword("Meera123A"));

		customer[12] = new Customers(12, "Nitin", "ACC112", 23000, "Nagpur", AccountType.CURRENT,
				PasswordUtil.hashPassword("Nitin123A"));

		customer[13] = new Customers(13, "Asha", "ACC113", 18500, "Kanpur", AccountType.SAVINGS,
				PasswordUtil.hashPassword("Asha1234A"));

		customer[14] = new Customers(14, "Vikas", "ACC114", 27500, "Patna", AccountType.CURRENT,
				PasswordUtil.hashPassword("Vikas123A"));

		counter = 15;

		System.out.println("Static Customer Data Loaded Successfully!");
	}

	// Admin Login

	public boolean login() {
		System.out.println("<-----------------Admin Login------------------->");
		int attempts = 3;

		while (attempts > 0) {
			System.out.println("Enter Admin Id");
			String adminId = sc.nextLine();
			System.out.println("Enter Admin Password");
			String adminPassword = sc.nextLine();
			if (adminUser.equalsIgnoreCase(adminId) && adminPass.equals(adminPassword)) {
				System.out.println("Login Successful!");
				System.out.println("Welcome " + adminUser);
				return true;
			}
			attempts--;

			System.out.println("Invalid Account Number or Password!");
			System.out.println("Remaining Attempts: " + attempts);

		}
		System.out.println("Too many failed attempts!");
		return false;
	}

	// Menu Display
	public int showMenu() {

		System.out.println("\n========== BANK MANAGEMENT SYSTEM ==========");
		System.out.println("Enter 1 for All Customers");
		System.out.println("Enter 2 for Search Customer By Name");
		System.out.println("Enter 3 for Add New Customer");
		System.out.println("Enter 4 for Delete Customer");
		System.out.println("Enter 5 for Search Customer By Account No");
		System.out.println("Enter 6 for Transfer Fund");
		System.out.println("Enter 7 for Deposit Money");
		System.out.println("Enter 8 for Withdraw Money");
		System.out.println("Enter 9 for Exit");
		System.out.println("===========================================");
		System.out.print("Enter Your Choice : ");

		return sc.nextInt();
	}

	// Main Application Loop
	public void run() {

		// first login then use
		if (!login()) {
			System.out.println("Application Closed!");
			return;
		}

		while (true) {

			int choice = showMenu();

			switch (choice) {

			case 1:
				allCustomer();
				break;

			case 2:
				searchByName();
				break;

			case 3:
				addCustomer();
				break;

			case 4:
				deleteCustomer();
				break;

			case 5:
				searchByAccountNumber();
				break;

			case 6:
				fundTransfer();
				break;

			case 7:
				depositFund();
				break;

			case 8:
				withdrawFund();
				break;

			case 9:
				System.out.println("Exit...");
				return;

			default:
				System.out.println("Invalid Choice!");
			}
		}
	}

	// Delete Customer
	public void deleteCustomer() {

		sc.nextLine();

		System.out.println("Enter Account No You Want To Delete");
		String accountNo = sc.nextLine().toLowerCase();

		boolean found = false;

		for (int i = 0; i < counter; i++) {

			if (customer[i].getAccountNo().toLowerCase().equals(accountNo)) {
				System.out.println("Enter password your account");
				String pwd = sc.nextLine();

				String storeHashPwd = customer[i].getHashPwd();
				boolean result = false;
				if (PasswordUtil.checkPassword(pwd, storeHashPwd)) {

					// Shift remaining elements left
					for (int j = i; j < counter - 1; j++) {
						customer[j] = customer[j + 1];
					}

					customer[counter - 1] = null;
					counter--;

					result = true;
					found = true;
					System.out.println("Customer Deleted Successfully");
					break;
				}

				if (!result) {
					System.out.println("Pasword is wrong");
				}
			}
		}

		if (!found) {
			System.out.println("Account Not Found");
		}
	}

	// Display All Customers
	public void allCustomer() {

		if (counter == 0) {
			System.out.println("No Customer Found!");
			return;
		}

		for (int i = 0; i < counter; i++) {

			System.out.println("Customer Name : " + customer[i].getName() + "\nCustomer Account No : "
					+ customer[i].getAccountNo());
		}

		System.out.println();
	}

	// Search Customer By Name
	public void searchByName() {

		sc.nextLine();

		System.out.println("Enter Customer Name");
		String s = sc.nextLine().toLowerCase();

		for (int i = 0; i < counter; i++) {

			if (customer[i].getName().toLowerCase().contains(s)) {

				System.out.println("Customer Name : " + customer[i].getName());
				System.out.println("Customer Account No : " + customer[i].getAccountNo());
				System.out.println("Customer Balance : " + customer[i].getBalance());
				System.out.println("Customer Branch Address : " + customer[i].getBranchAddress());
				System.out.println("Customer Account Type : " + customer[i].getAccount());
				// System.out.println("Customer passowrd is :" + customer[i].getHashPwd());
			}
		}

		System.out.println();
	}

	// Search Customer By Account Number
	public void searchByAccountNumber() {

		sc.nextLine();

		System.out.println("Enter Account Number");
		String s = sc.nextLine().toLowerCase();

		for (int i = 0; i < counter; i++) {

			if (customer[i].getAccountNo().toLowerCase().contains(s)) {

				System.out.println("Customer Name : " + customer[i].getName());
				System.out.println("Customer Account No : " + customer[i].getAccountNo());
				System.out.println("Customer Balance : " + customer[i].getBalance());
				System.out.println("Customer Branch Address : " + customer[i].getBranchAddress());
				System.out.println("Customer Account Type : " + customer[i].getAccount());
			}
		}

		System.out.println();
	}

	// Add New Customer
	public void addCustomer() {

		sc.nextLine();

		System.out.println("Enter Name : ");
		String name = sc.nextLine();

		System.out.println("Enter Account No : ");
		String accountNo = sc.nextLine();

		System.out.println("Enter Initial Deposit : ");
		double balance = sc.nextDouble();

		sc.nextLine();

		System.out.println("Enter Branch Address : ");
		String branchAddress = sc.nextLine();
		System.out.println("Enter password for protect your account...");
		String password = sc.nextLine();

		String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).{8,}$";

		if (!password.matches(regex)) {
			System.out.println("Invalid Password!");
			System.out.println("Use 8 characters, uppercase, lowercase and digit.");
			return;
		}

		String hashPwd = PasswordUtil.hashPassword(password);

		System.out.println("Select Account Type");
		System.out.println("1. Current Account");
		System.out.println("2. Saving Account");

		AccountType account = null;

		int c = sc.nextInt();

		switch (c) {

		case 1:
			account = AccountType.CURRENT;
			break;

		case 2:
			account = AccountType.SAVINGS;
			break;
		default:
			System.err.println("Enter correct Account Type");
		}

		customer[counter] = new Customers(counter, name, accountNo, balance, branchAddress, account, hashPwd);

		counter++;

		System.out.println("Customer Added Successfully");
	}

	// Deposit Money
	public void depositFund() {

		sc.nextLine();

		System.out.println("Enter Account No For Deposit");
		String accountNo = sc.nextLine().toLowerCase();

		boolean found = false;

		for (int i = 0; i < counter; i++) {

			if (customer[i].getAccountNo().toLowerCase().contains(accountNo)) {

				System.out.println("Current Balance : " + customer[i].getBalance());

				System.out.println("Enter Deposit Amount :");
				double depositAmount = sc.nextDouble();

				customer[i].deposit(depositAmount);

				System.out.println("Amount Deposited Successfully!");
				System.out.println("Updated Balance : " + customer[i].getBalance());

				found = true;
				break;
			}
		}

		if (!found) {
			System.err.println("Account Not Found");
		}
	}

	// Withdraw Money
	public void withdrawFund() {

		sc.nextLine();

		System.out.println("Enter Account No For Withdraw");
		String accountNo = sc.nextLine().toLowerCase();

		boolean found = false;

		for (int i = 0; i < counter; i++) {

			if (customer[i].getAccountNo().toLowerCase().contains(accountNo)) {

				System.out.println("Current Balance : " + customer[i].getBalance());

				System.out.println("Enter Withdraw Amount :");
				double withdrawAmount = sc.nextDouble();

				customer[i].withdraw(withdrawAmount);

				System.out.println("Amount Withdraw Successfully!");
				System.out.println("Updated Balance : " + customer[i].getBalance());

				found = true;
				break;
			}
		}

		if (!found) {
			System.err.println("Account Not Found");
		}
	}

	// Transfer Money Between Accounts
	public void fundTransfer() {

		sc.nextLine();

		System.out.println("Enter Sender Account No");
		String senderAccountNo = sc.nextLine().toLowerCase();

		System.out.println("Enter Receiver Account No");
		String receiverAccountNo = sc.nextLine().toLowerCase();

		System.out.println("Enter Amount");
		double amount = sc.nextDouble();

		for (int i = 0; i < counter; i++) {

			if (customer[i].getAccountNo().toLowerCase().contains(senderAccountNo)) {
				customer[i].withdraw(amount);
			}

			if (customer[i].getAccountNo().toLowerCase().contains(receiverAccountNo)) {
				customer[i].deposit(amount);
			}
		}

		System.out.println("Fund Transfer Successfully!");
	}
}
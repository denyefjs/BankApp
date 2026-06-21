package bank.account;

import java.util.Random;

/**
 * Represents a bank account. Stores the owner's name, account number, balance
 * and PIN code.
 */
class BankAccount {

	private String ownerName = new String();
	private String accountNumber = new String();
	private double balance = 0;
	private String pincode;
	
	/**
	 * Creates a new bank account. A unique account number is generated
	 * automatically and the initial balance is set to 0.
	 * 
	 * @param ownerName      the owner's full name
	 * @param inputedPincode the account PIN code
	 */
	public BankAccount(String ownerName, String inputedPincode) {
		this.ownerName = ownerName;
		this.accountNumber = generateAccountNumber();
		this.balance = 0;
		this.pincode = inputedPincode;
	}

	/**
	 * Returns the owner name
	 * 
	 * @return the owner's name
	 */
	public String getOwnerName() {
		return ownerName;
	}

	/**
	 * Returns the account number.
	 * 
	 * @return the account number
	 */
	public String getAccountNumber() {
		return accountNumber;
	}
	
	/**
	 * Returns the current account balance.
	 * 
	 * @return the current balance
	 */
	public double getBalance() {
		return this.balance;
	}

	/**
	 * Deposits money into the account.
	 * 
	 * @param amount the amount to deposit
	 */
	public void deposit(double amount) {
		this.balance += amount;
	}

	/**
	 * Withdraws money from the account.
	 * 
	 * @param amount the amount to withdraw
	 */
	public void withdraw(double amount) {
		this.balance -= amount;
	}

	/**
	 * Generates a random 16-digit account number.
	 * 
	 * @return the generated account number
	 */
	private String generateAccountNumber() {
		Random random = new Random();
		String newAccountNumber = new String();

		for (int i = 0; i < 16; i++) {
			newAccountNumber += random.nextInt(10);
		}

		return newAccountNumber;
	}

	/**
	 * Returns the formatted account number with spaces.
	 * 
	 * @param accountNumber the account number to format
	 * @return the formatted account number
	 */
	public String getFormattedAccountNumber(String accountNumber) {
		return spaceInsert(accountNumber);
	}

	/**
	 * Inserts a space after every four digits.
	 * 
	 * @param accountNumber the account number
	 * @return the formatted account number with spaces
	 */
	public String spaceInsert(String accountNumber) {
		StringBuilder accountNumberWithSpaces = new StringBuilder();

		for (int i = 0; i < (accountNumber.length()); i++) {
			accountNumberWithSpaces.append(accountNumber.charAt(i));

			if ((i + 1) % 4 == 0 && i != (accountNumber.length() - 1)) {
				accountNumberWithSpaces.append(" ");
			}
		}
		return accountNumberWithSpaces.toString();
	}

	/**
	 * Checks whether the entered PIN code matches the account PIN code.
	 * 
	 * @param inputedPincode the entered PIN code
	 * @return true if the PIN code is correct, otherwise false
	 */
	public boolean isPincodeCorrect(String inputedPincode) {
		if (this.pincode.equals(inputedPincode)) {
			return true;
		} else {
			return false;
		}
	}
}

package bank.account;

import java.util.*;

public class BankApp {

	private static final int PIN_LENGTH = 4;
	private static final int ACCOUNT_NUMBER_LENGTH = 16;

	/**
	 * The entry point of the application. Creates the scanner and the account list,
	 * then starts the main menu.
	 * 
	 * @param args command-line arguments
	 */
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArrayList<BankAccount> accountsList = new ArrayList<>();
		enterMenu(scanner, accountsList);
		scanner.close();
	}

	/**
	 * Displays the main menu of the application and controls the program flow. The
	 * user can log in, create a new account or exit the application.
	 * 
	 * @param scanner      - the input scanner
	 * @param accountsList the list of all bank accounts
	 */
	public static void enterMenu(Scanner scanner, ArrayList<BankAccount> accountsList) {
		System.out.println("===================================================");
		System.out.println("                     BANK APP");
		System.out.println("===================================================\n");

		boolean exit = false;
		int headlineCounter = 0;
		while (exit == false) {
			if (headlineCounter == 0) {
				System.out.println("\n---------------------------------------------------");
				System.out.println("                    ENTER MENU                       ");
				System.out.println("---------------------------------------------------\n");
				System.out.println("\n1 - Log in" + "\n2 - Create an account" + "\n0 - Exit\n");
			}

			int choice = integerInput(scanner);

			// options
			switch (choice) {
			case 1:
				BankAccount currentAccount = authorization(scanner, accountsList);
				if (currentAccount != null) {
					accountMenu(scanner, currentAccount, accountsList);
				}
				break;
			case 2:
				createAccount(scanner, accountsList);
				break;
			case 0:
				exit = true;
				break;
			default:
				System.out.println("Please choose one of the option");
				headlineCounter++;
			}
		}

	}

	/**
	 * Creates a new bank account and adds it to the account list. The method
	 * collects the user's first name, last name and PIN code, then displays the
	 * generated account number.
	 * 
	 * 
	 * @param scanner      the input scanner
	 * @param accountsList the list of all bank accounts
	 */
	public static void createAccount(Scanner scanner, ArrayList<BankAccount> accountsList) {
		System.out.println("\n------------------  NEW ACCOUNT  ------------------\n\n");

		System.out.println("Enter your first name: ");
		String firstName = nameInput(scanner);

		System.out.println("\nEnter your last name: ");
		String lastName = nameInput(scanner);

		String name = (firstName + " " + lastName).toUpperCase();

		String pincode = createPincode(scanner);
		BankAccount account = new BankAccount(name, pincode);
		accountsList.add(account);

		String accountNumber = account.getAccountNumber();
		System.out.println("\nName: " + account.getOwnerName());
		System.out.println("Number: " + account.getFormattedAccountNumber(accountNumber));

	}

	/**
	 * Creates and confirms a new PIN code. The user must enter the same PIN code
	 * twice.
	 * 
	 * @param scanner the input scanner
	 * @return the confirmed PIN code
	 */
	public static String createPincode(Scanner scanner) {

		System.out.println("\nCreate your PIN Code: ");
		String pincode = pincodeInput(scanner);

		System.out.println("\n" + "Please enter your new PIN Code one more time: ");
		String repeatPincode = pincodeInput(scanner);

		while (!pincode.equals(repeatPincode)) {
			System.out.println("\nPIN codes do not match. Please repeat!\n");
			repeatPincode = pincodeInput(scanner);
		}
		return pincode;
	}

	/**
	 * 
	 * Authenticates a user by account number and PIN code.
	 * 
	 * @param scanner      - the input scanner
	 * @param accountsList - the list of all accounts
	 * @return the authenticated account or null if authentication fails
	 */
	public static BankAccount authorization(Scanner scanner, ArrayList<BankAccount> accountsList) {

		System.out.println("\n------------------ AUTHORISATION ------------------\n\n");
		boolean againAccountNumber = false;
		do {
			BankAccount currentAccount = searchAccount(accountsList, scanner);
			if (currentAccount == null) {
				System.out.println("Account not found");
				againAccountNumber = retryMenu(scanner);

			} else {
				againAccountNumber = false;
				boolean pincodeStatus = checkPincode(scanner, currentAccount);
				if (pincodeStatus) {
					return currentAccount;
				}
			}

		} while (againAccountNumber);// loop end
		return null;

	}

	/**
	 * 
	 * Searches for an account by its account number.
	 * 
	 * @param accountsList - the list of all accounts
	 * @param scanner      - the input scanner
	 * @return the found account or null if no matching account exists
	 */
	public static BankAccount searchAccount(ArrayList<BankAccount> accountsList, Scanner scanner) {
		BankAccount currentAccount = null;
		String inputedAccountNumber = accountNumberInput(scanner);
		for (BankAccount account : accountsList) {
			if (inputedAccountNumber.equals(account.getAccountNumber())) {
				currentAccount = account;
			}
		}
		return currentAccount;
	}

	/**
	 * Checks whether the entered PIN code matches the account PIN. The user has up
	 * to four attempts.
	 * 
	 * @param scanner        - the input scanner
	 * @param currentAccount - the account being authenticated
	 * @return true if the PIN code is correct, otherwise false
	 */
	public static boolean checkPincode(Scanner scanner, BankAccount currentAccount) {
		System.out.println("\nEnter the PIN-Code: ");

		boolean pincodeStatus = false;
		for (int i = 0; i <= 3; i++) {

			String inputedPincode = pincodeInput(scanner);
			pincodeStatus = currentAccount.isPincodeCorrect(inputedPincode);

			if (pincodeStatus) {
				return pincodeStatus;
			} else if (i < 3) {
				System.out.println("Please try again   |   Attemps remaining: " + (3 - i));
			} else {
				System.out.println("Authorisation could not be completed because of too many attempts");
			}
		}
		return pincodeStatus;
	}

	/**
	 * 
	 * Displays the account menu and allows the user to perform account-related
	 * operations.
	 * 
	 * @param scanner        - the input scanner
	 * @param currentAccount - the currently logged-in account
	 * @param accountsList   - the list of all accounts
	 */
	public static void accountMenu(Scanner scanner, BankAccount currentAccount, ArrayList<BankAccount> accountsList) {

		int choice = 0;
		boolean exit = false;

		while (!exit) {
			System.out.println("\n---------------------------------------------------");
			System.out.println("                    ACCOUNT MENU                    ");
			System.out.println("---------------------------------------------------\n\n");
			System.out.println("Welcome, " + currentAccount.getOwnerName() + "\n" + "\n" + "Card: "
					+ currentAccount.getFormattedAccountNumber(currentAccount.getAccountNumber()) + "\n" + "Balance: "
					+ currentAccount.getBalance() + "\n");
			System.out.println("1 - Deposit\n" + "2 - Withdraw\n" + "3 - Money transfer\n" + "4 - Logout\n");
			choice = integerInput(scanner);

			// validation for the choose
			switch (choice) {
			// deposit
			case 1:
				makeDeposit(scanner, currentAccount);
				break;

			// withdraw
			case 2:
				makeWithdraw(scanner, currentAccount);
				break;

			// money transfer
			case 3:
				makeMoneyTransfer(currentAccount, scanner, accountsList);
				break;

			// logout
			case 4:
				exit = true;
				break;
			default:
				System.out.println("\nPlease choose one of the option\n");
			}
		}
	}

	/**
	 * Deposits money into the specified account. The amount is validated before the
	 * deposit is made.
	 * 
	 * @param scanner - the input scanner
	 * @param account - the account that receives the money
	 */
	public static void makeDeposit(Scanner scanner, BankAccount account) {
		System.out.println("\n--------------------  DEPOSIT  --------------------\n");

		System.out.println("Enter the desired amount: ");
		double amount = moneyInput(scanner);
		account.deposit(amount);
		System.out.println("Actually balance: " + account.getBalance());
	}

	/**
	 * Withdraws money from the specified account. The withdrawal is performed only
	 * if sufficient funds are available.
	 * 
	 * @param scanner - the input scanner
	 * @param account - the account from which money is withdrawn
	 */
	public static void makeWithdraw(Scanner scanner, BankAccount account) {
		System.out.println("\n-------------------  WITHDRAW  --------------------\n");

		System.out.println("Enter the desired amount:");
		double amount = moneyInput(scanner);

		if (account.getBalance() >= amount) {
			account.withdraw(amount);
			System.out.println("Actually balance: " + account.getBalance());
		} else {
			System.out.println("The amount is higher than your balance");
		}

	}

	/**
	 * Make money transfer from "sender" to "recipient". recipent is the return
	 * value from the method searchAccount()
	 * 
	 * @param sender       - the sender Account
	 * @param scanner      - the input scanner
	 * @param accountsList - the list of all accounts
	 */
	public static void makeMoneyTransfer(BankAccount sender, Scanner scanner, ArrayList<BankAccount> accountsList) {

		System.out.println("\n-----------------  MONEY TRANSFER  ----------------\n");

		BankAccount recipient = null;
		boolean running = true;
		boolean againAmount = true;
		boolean againSearchAccount = true;
		double amount = 0;
		while (running) {

			// Searching the recipient account
			while (againSearchAccount) {

				recipient = searchAccount(accountsList, scanner);
				if (recipient == null) {
					System.out.println("Account not found");
					running = againSearchAccount = retryMenu(scanner);

				} else if (sender == recipient) {
					System.out.println("You entered your current account number.\nPlease write another one");
					running = againSearchAccount = retryMenu(scanner);

				} else {
					againSearchAccount = false;
				}
			}

			if (recipient != null) {
				// inputing of the amount

				while (againAmount) {
					System.out.println("\nEnter the desired amount: ");
					amount = moneyInput(scanner);

					if (sender.getBalance() >= amount && amount > 0) {
						break;
					} else {
						System.out.println("\nThe amount is higher than your balance");
						running = againAmount = retryMenu(scanner);
					}
				}

				// money transfer
				if (sender.getBalance() >= amount && amount > 0) {
					// money transfer confirm
					int choice = confirmMoneyTransfer(recipient, amount, scanner);

					switch (choice) {
					case 1:
						sender.withdraw(amount);
						recipient.deposit(amount);
						running = false;
						break;

					case 2:
						againAmount = true;
						break;
					case 3:
						againSearchAccount = true;
						againAmount = false;
						break;
					case 0:
						running = false;
						break;
					default:
						System.out.println("Choose one of the options");
						break;
					}

				}
			}
		}
	}

	/**
	 * Prompt user to confirm the money transfer with a number input
	 * 
	 * @param recipientAccount - the recipient Account
	 * @param amount           - the amount of money
	 * @param scanner          - the input scanner
	 * @return - the choice of the user in boolean form (true - confirmed | false
	 *         didn't confirmed)
	 */
	public static int confirmMoneyTransfer(BankAccount recipient, double amount, Scanner scanner) {
		System.out.println("\nRecipient found: " + recipient.getOwnerName() + "\nTransfer " + amount + " € ?");
		while (true) {
			System.out.println("\n1 - Confirm \n2 - Change amount \n3 - Change account number  \n0 - Cancel");
			int choice = integerInput(scanner);

			switch (choice) {
			case 1:
				return 1;
			case 2:
				return 2;
			case 3:
				return 3;
			case 0:
				return 0;
			default:
				System.out.println("Choose one of the options");
				continue;
			}
		}
	}

	/**
	 * Ask the user to chose the option and validate the integer input
	 * 
	 * @param scanner
	 * @return
	 */
	public static int integerInput(Scanner scanner) {
		while (true) {
			String numberString = scanner.nextLine();
			try {
				return Integer.parseInt(numberString);
			} catch (NumberFormatException e) {
				System.out.println("\nPlease enter a number");
				continue;
			}
		}

	}

	/**
	 * Reads and validates a positive money amount.
	 * 
	 * @param scanner - the input scanner
	 * @return a validated positive amount
	 */
	public static double moneyInput(Scanner scanner) {
		double number;
		while (true) {

			String numberString = scanner.nextLine();

			try {
				number = Double.parseDouble(numberString);
			} catch (NumberFormatException e) {
				System.out.println("\nPlease enter a number");
				continue;
			}
			if (number > 0) {
				return number;

			} else {
				System.out.println("Enter a positive number");
				continue;
			}
		}
	}

	/**
	 * Scans the inputed account number. Than it removes whitespaces and validate
	 * the account number of digits and amount of symbols and return it
	 * 
	 * @param scanner- the input scanner
	 * @return the validated account number
	 */
	public static String accountNumberInput(Scanner scanner) {
		System.out.println("Enter the account number:");

		while (true) {
			String inputedAccountNumber = scanner.nextLine();
			inputedAccountNumber = inputedAccountNumber.replaceAll("\\s+", "");

			// validation of the number of characters
			if (inputedAccountNumber.length() != ACCOUNT_NUMBER_LENGTH) {
				System.out.println("Please write 16 digits");
				continue;
			}

			// validation of digit
			int nonDigitCount = 0;
			for (int i = 0; i < inputedAccountNumber.length(); i++) {
				char number = inputedAccountNumber.charAt(i);
				if (!Character.isDigit(number)) {
					System.out.println("Please write only digits");
					nonDigitCount++;
					break;
				}
			}

			if (nonDigitCount == 0) {
				return inputedAccountNumber;
			}
		}
	}

	/**
	 * Prompts user to try again or exit to enter menu after an input mistake.
	 * 
	 * is used by makeTransferMoney()
	 * 
	 * @param scanner - the input scanner
	 * @return users choice (true - try again; false - exit to account menu)
	 */
	public static boolean retryMenu(Scanner scanner) {

		while (true) {

			System.out.println("\n1 - Try again" + "\n0 - Exit to menu");
			int choice = integerInput(scanner);
			switch (choice) {
			case 1:
				return true;
			case 0:
				return false;
			default:
				System.out.println("Choose one of the options");
			}
		}

	}

	/**
	 * Scan the inputed pincode. Than it removes whitespaces and validate the
	 * pincode of digits and amount of symbols and return it
	 * 
	 * @param scanner- the input scanner
	 * @return the validated pincode
	 */
	public static String pincodeInput(Scanner scanner) {
		while (true) {
			String inputedPincode = scanner.nextLine();
			inputedPincode = inputedPincode.replaceAll("\\s+", "");

			// validation of the number of characters
			if (inputedPincode.length() != PIN_LENGTH) {
				System.out.println("Please write four digits");
				continue;
			}

			// validation of digit
			int nonDigitCount = 0;
			for (int i = 0; i < inputedPincode.length(); i++) {
				char number = inputedPincode.charAt(i);
				if (!Character.isDigit(number)) {
					System.out.println("Please write only digits");
					nonDigitCount++;
					break;
				}
			}

			if (nonDigitCount == 0) {
				return inputedPincode;
			}
		}
	}

	/**
	 * Reads and validates a person's name. Only letters, spaces, apostrophes,
	 * hyphens and dots are allowed.
	 * 
	 * @param scanner - the input scanner
	 * @return the validated name
	 */
	public static String nameInput(Scanner scanner) {

		while (true) {
			String name = scanner.nextLine();
			int invalidSymbols = 0;
			for (int i = 0; i < name.length(); i++) {
				char currentCharacter = name.charAt(i);
				if (!(Character.isLetter(currentCharacter) || Character.isWhitespace(currentCharacter)
						|| (currentCharacter == '\'') || (currentCharacter == '-') || (currentCharacter == '.'))) {
					invalidSymbols++;
				}
			}

			if (invalidSymbols == 0) {
				return name;
			} else {
				System.out.println("You can enter only letters, spaces \nand this special symbols ( ' , - , . ) ");
			}
		}
	}
}

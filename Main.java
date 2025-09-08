import java.util.Scanner;
import java.util.ArrayList;

class Bank {
    String bank_name;
    String name;
    float i;
    int AC_no;
    String Type;
    public Scanner sc = new Scanner(System.in);

    // Method to get account details
    public void getdata() {
        System.out.println("Name of the bank:");
        bank_name = sc.nextLine();
        System.out.println("Name of the candidate:");
        name = sc.nextLine();
        System.out.println("Initial balance:");
        i = sc.nextFloat();
        System.out.println("Enter the account no:");
        AC_no = sc.nextInt();
        System.out.println("Enter type of the account (C/S/L):");
        Type = sc.next();
        sc.nextLine();  // Consume newline left after nextInt() or nextFloat()
    }

    // Method to display account details
    public void Disply() {
        System.out.println("Name of the bank: " + bank_name);
        System.out.println("Name of the candidate: " + name);
        System.out.println("Initial balance: " + i);
        System.out.println("The account no: " + AC_no);
        System.out.println("Type of the account (C/S/L): " + Type);
    }

    // Method to deposit money
    public void deposit() {
        float b;
        System.out.println("Enter the amount to deposit:");
        b = sc.nextFloat();
        i += b;
        Disply(); 
    }

    // Method to withdraw money
    public void withdraw() {
        float b;
        System.out.println("Enter the amount to withdraw:");
        b = sc.nextFloat();
        if (b > i) {
            System.out.println("Insufficient balance!");
        } else {
            i -= b;
            Disply(); 
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Bank> accounts = new ArrayList<>();  // List to store multiple accounts

        int choice;
        do {
            System.out.println("\nSelect an option:");
            System.out.println("1. Create a new account");
            System.out.println("2. Select an existing account");
            System.out.println("3. Exit");
            choice = sc.nextInt();
            sc.nextLine();  // Consume the newline left by nextInt()

            switch (choice) {
                case 1:
                    // Create a new account
                    Bank newAccount = new Bank();
                    newAccount.getdata();
                    accounts.add(newAccount);
                    System.out.println("Account created successfully!");
                    break;

                case 2:
                    // Select an existing account
                    System.out.println("Enter the account number to select:");
                    int accountNo = sc.nextInt();
                    sc.nextLine();  // Consume newline

                    // Search for the account by account number
                    Bank selectedAccount = null;
                    for (Bank account : accounts) {
                        if (account.AC_no == accountNo) {
                            selectedAccount = account;
                            break;
                        }
                    }

                    if (selectedAccount != null) {
                        // Account found, proceed with options
                        int accountChoice;
                        do {
                            System.out.println("\nSelect an option for Account No: " + accountNo);
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Display Account Info");
                            System.out.println("4. Back to main menu");
                            accountChoice = sc.nextInt();
                            sc.nextLine();  // Consume newline

                            switch (accountChoice) {
                                case 1:
                                    selectedAccount.deposit();
                                    break;
                                case 2:
                                    selectedAccount.withdraw();
                                    break;
                                case 3:
                                    selectedAccount.Disply();
                                    break;
                                case 4:
                                    System.out.println("Returning to main menu...");
                                    break;
                                default:
                                    System.out.println("Invalid choice, please try again.");
                                    break;
                            }
                        } while (accountChoice != 4);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
                    break;
            }
        } while (choice != 3);

        sc.close();  // Close the scanner
    }
}

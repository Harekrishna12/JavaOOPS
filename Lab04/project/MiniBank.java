import java.util.Objects;
import java.util.Scanner;

public class MiniBank{

    public static void main(String[] args) {
        BankInfo bankInfo = new BankInfo("MiniBank", "Downtown Branch");
        System.out.println(bankInfo);
        System.out.println();

        Account account = new Account("Tirt", 5000);
        Account sameAccount = new Account(account.getAccountNumber(), account.getOwnerName(), account.getBalance());

        System.out.println("Account details:");
        System.out.println(account);
        System.out.println("Equal? " + account.equals(sameAccount));

        Object sampleObject = account;
        if (sampleObject instanceof Account) {
            System.out.println("This is an Account object.");
        }

        Customer customer = new Customer("Kavya", "alice@example.com", "9876543210",
                new Customer.Address("12 Main Street", "Mumbai", "400001"));
        Customer copiedCustomer = customer.clone();
        System.out.println("Customer address: " + customer.getAddress().getLine());
        System.out.println("Cloned address: " + copiedCustomer.getAddress().getLine());
        System.out.println();

        System.out.println("Mobile valid: " + Validator.isValidMobile("9876543210") + " | invalid: " + Validator.isValidMobile("12345"));
        System.out.println("Email valid: " + Validator.isValidEmail("abc@xyz.com") + " | invalid: " + Validator.isValidEmail("abc"));
        System.out.println("PAN valid: " + Validator.isValidPan("ABCDE1234F") + " | invalid: " + Validator.isValidPan("ABC12"));
        System.out.println("IFSC valid: " + Validator.isValidIfsc("SBIN0001234") + " | invalid: " + Validator.isValidIfsc("ABC123"));

        Command command = CommandParser.parse("DEPOSIT AC0001 500");
        System.out.println("Parsed command: type=" + command.type() + ", accountNumber=" + command.accountNumber() + ", amount=" + command.amount());
        System.out.println(StatementFormatter.buildStatement(account));
        System.out.println();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean exitRequested = false;

            while (!exitRequested) {
                printMenu();
                int choice = readChoice(scanner);
                MenuOption option = MenuOption.fromChoice(choice);

                exitRequested = switch (option) {
                    case OPEN_ACCOUNT -> {
                        System.out.println("Open Account - to be implemented in a later lab");
                        yield false;
                    }
                    case DEPOSIT -> {
                        System.out.println("Deposit - to be implemented in a later lab");
                        yield false;
                    }
                    case WITHDRAW -> {
                        System.out.println("Withdraw - to be implemented in a later lab");
                        yield false;
                    }
                    case TRANSFER -> {
                        System.out.println("Transfer - to be implemented in a later lab");
                        yield false;
                    }
                    case EXIT -> {
                        System.out.println("Goodbye! Thank you for using MiniBank.");
                        yield true;
                    }
                };
            }
        }
    }

    private static void printMenu() {
        System.out.println("MiniBank Menu:");
        System.out.println("1. Open Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int readChoice(Scanner scanner) {
        if (!scanner.hasNextInt()) {
            return 5;
        }

        int choice = scanner.nextInt();
        scanner.nextLine();
        return (choice >= 1 && choice <= 5) ? choice : 5;
    }

    public record BankInfo(String name, String branch) {
    }

    private enum MenuOption {
        OPEN_ACCOUNT(1),
        DEPOSIT(2),
        WITHDRAW(3),
        TRANSFER(4),
        EXIT(5);

        private final int choice;

        MenuOption(int choice) {
            this.choice = choice;
        }

        public static MenuOption fromChoice(int choice) {
            for (MenuOption option : values()) {
                if (option.choice == choice) {
                    return option;
                }
            }
            throw new IllegalArgumentException("Invalid menu choice: " + choice);
        }
    }
}

class Customer implements Cloneable {

    private static long customerCounter = 100;

    private final String customerId;
    private final String name;
    private final String email;
    private final String mobile;
    private Address address;

    public Customer(String name, String email, String mobile) {
        this(name, email, mobile, null);
    }

    public Customer(String name, String email, String mobile, Address address) {
        this.customerId = generateCustomerId();
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.address = address;
    }

    private static String generateCustomerId() {
        return "CUST" + (++customerCounter);
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getMobile() {
        return mobile;
    }

    public Address getAddress() {
        return address;
    }

    @Override
    public Customer clone() {
        try {
            Customer copiedCustomer = (Customer) super.clone();
            if (this.address != null) {
                copiedCustomer.address = new Address(this.address.getLine(), this.address.getCity(), this.address.getPincode());
            }
            return copiedCustomer;
        } catch (CloneNotSupportedException exception) {
            throw new AssertionError(exception);
        }
    }

    public static class Address {
        private final String line;
        private final String city;
        private final String pincode;

        public Address(String line, String city, String pincode) {
            this.line = line;
            this.city = city;
            this.pincode = pincode;
        }

        public String getLine() {
            return line;
        }

        public String getCity() {
            return city;
        }

        public String getPincode() {
            return pincode;
        }
    }
}

class Account {

    private static long accountCounter = 0;

    private final String accountNumber;
    private String ownerName;
    private long balance;
    private boolean active;

    public Account(String ownerName, long openingBalance) {
        this(generateAccountNumber(), ownerName, openingBalance);
    }

    public Account(String ownerName) {
        this(ownerName, 0);
    }

    public Account(String accountNumber, String ownerName, long balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
        this.active = true;
    }

    private static String generateAccountNumber() {
        return String.format("AC%04d", ++accountCounter);
    }

    public boolean deposit(long amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(long amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public long getBalance() {
        return balance;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public String toString() {
        return "Account[accountNumber=" + accountNumber + ", ownerName=" + ownerName + ", balance=" + balance + "]";
    }

    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (otherObject == null || getClass() != otherObject.getClass()) {
            return false;
        }

        Account otherAccount = (Account) otherObject;
        return Objects.equals(accountNumber, otherAccount.accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }
}

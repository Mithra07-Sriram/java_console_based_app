import java.util.*;

class Customer {
    private static int idCounter = 1;
    private int id;
    private String name;
    private String password;
    private double balance;
    private List<String> transactions;

    public Customer(String name, String password, double balance) {
        this.id = idCounter++;
        this.name = name;
        this.password = password;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPassword() { return password; }
    public double getBalance() { return balance; }
    public List<String> getTransactions() { return transactions; }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited ₹" + amount + ". Balance: ₹" + balance);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        transactions.add("Withdrew ₹" + amount + ". Balance: ₹" + balance);
        return true;
    }

    public boolean sendMoney(Customer receiver, double amount) {
        if (amount > balance) return false;
        balance -= amount;
        receiver.receiveMoney(amount, this.name);
        transactions.add("Sent ₹" + amount + " to " + receiver.getName() + ". Balance: ₹" + balance);
        return true;
    }

    public void receiveMoney(double amount, String senderName) {
        balance += amount;
        transactions.add("Received ₹" + amount + " from " + senderName + ". Balance: ₹" + balance);
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Customer> customers = new ArrayList<>();
    static String adminUsername = "admin", adminPassword = "admin123";

    public static void main(String[] args) {
        // Predefined customers
        customers.add(new Customer("Alice", "alice123", 10000));
        customers.add(new Customer("Bob", "bob123", 8000));
        customers.add(new Customer("Carol", "carol123", 12000));

        while (true) {
            System.out.println("\n1. Admin Login\n2. Customer Login\n3. Sign Up\n4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: adminLogin(); break;
                case 2: customerLogin(); break;
                case 3: signUp(); break;
                case 4: System.exit(0);
                default: System.out.println("Invalid option");
            }
        }
    }

    static void adminLogin() {
        System.out.print("Enter admin username: ");
        String uname = sc.nextLine();
        System.out.print("Enter admin password: ");
        String pwd = sc.nextLine();

        if (uname.equals(adminUsername) && pwd.equals(adminPassword)) {
            System.out.println("\n--- Admin Panel ---");
            for (Customer c : customers) {
                System.out.println("ID: " + c.getId() + ", Name: " + c.getName() + ", Balance: ₹ " + c.getBalance());
            }
        } else {
            System.out.println("Invalid credentials");
        }
    }

    static void customerLogin() {
        System.out.print("Enter customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        Customer customer = getCustomerById(id);
        if (customer == null) {
            System.out.println("Customer not found");
            return;
        }

        System.out.print("Enter password: ");
        String pwd = sc.nextLine();

        if (!customer.getPassword().equals(pwd)) {
            System.out.println("Incorrect password");
            return;
        }

        while (true) {
            System.out.println("\nWelcome, " + customer.getName());
            System.out.println("1. Deposit\n2. Withdraw\n3. Send Money\n4. View Balance\n5. View Transactions\n6. Logout");
            System.out.print("Choose option: ");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dAmt = sc.nextDouble();
                    customer.deposit(dAmt);
                    System.out.println("Amount deposited.");
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wAmt = sc.nextDouble();
                    if (customer.withdraw(wAmt)) {
                        System.out.println("Amount withdrawn.");
                    } else {
                        System.out.println("Insufficient funds.");
                    }
                    break;
                case 3:
                    System.out.print("Enter receiver ID: ");
                    int rid = sc.nextInt();
                    Customer receiver = getCustomerById(rid);
                    if (receiver == null || receiver == customer) {
                        System.out.println("Invalid receiver.");
                        break;
                    }
                    System.out.print("Enter amount to send: ");
                    double sendAmt = sc.nextDouble();
                    if (customer.sendMoney(receiver, sendAmt)) {
                        System.out.println("Money sent successfully.");
                    } else {
                        System.out.println("Insufficient funds.");
                    }
                    break;
                case 4:
                    System.out.println("Current Balance: ₹" + customer.getBalance());
                    break;
                case 5:
                    System.out.println("--- Transactions ---");
                    for (String txn : customer.getTransactions()) {
                        System.out.println(txn);
                    }
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    static void signUp() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Set password: ");
        String pass = sc.nextLine();
        System.out.print("Initial deposit: ");
        double amt = sc.nextDouble();

        Customer newCust = new Customer(name, pass, amt);
        customers.add(newCust);
        System.out.println("Account created! Your ID is: " + newCust.getId());
    }

    static Customer getCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getId() == id) return c;
        }
        return null;
    }
}

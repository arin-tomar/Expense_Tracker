import java.util.*;

public class ExpenseTracker {

    static class Transaction {
        String type; 
        String category;
        double amount;
        String date;

        public Transaction(String type, String category, double amount, String date) {
            this.type = type;
            this.category = category;
            this.amount = amount;
            this.date = date;
        }

        @Override
        public String toString() {
            return type + " | " + category + " | ₹" + amount + " | " + date;
        }
    }

    private static List<Transaction> transactions = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Expense Tracker Menu =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View All Transactions");
            System.out.println("4. Show Summary");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    addTransaction("Income");
                    break;
                case 2:
                    addTransaction("Expense");
                    break;
                case 3:
                    viewTransactions();
                    break;
                case 4:
                    showSummary();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

    private static void addTransaction(String type) {
        System.out.print("Enter category: ");
        String category = scanner.nextLine();
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // clear buffer
        System.out.print("Enter date (yyyy-mm-dd): ");
        String date = scanner.nextLine();

        Transaction transaction = new Transaction(type, category, amount, date);
        transactions.add(transaction);
        System.out.println(type + " added successfully.");
    }

    private static void viewTransactions() {
        System.out.println("\n--- All Transactions ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    private static void showSummary() {
        double totalIncome = 0, totalExpense = 0;

        for (Transaction t : transactions) {
            if (t.type.equalsIgnoreCase("Income")) {
                totalIncome += t.amount;
            } else {
                totalExpense += t.amount;
            }
        }

        System.out.println("\n--- Summary ---");
        System.out.println("Total Income: ₹" + totalIncome);
        System.out.println("Total Expense: ₹" + totalExpense);
        System.out.println("Current Balance: ₹" + (totalIncome - totalExpense));
    }
}

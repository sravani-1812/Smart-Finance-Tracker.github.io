package ui;
import dao.TransactionDAO;
import dao.UserDAO;
import java.util.*;
import model.Transaction;
import model.User;
public class Main {
    public static void main(String[] args)throws Exception {
        Scanner sc=new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        TransactionDAO transactionDAO = new TransactionDAO();
        System.out.println("=== Smart Finance Tracker ===");
        User user = null;
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.print("Enter choice: ");
        int choice1 = sc.nextInt();
        sc.nextLine();
         if (choice1 == 1) {
            System.out.print("Username: ");
            String uname = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();

            user = userDAO.login(uname, pass);
            if (user != null) {
                System.out.println("Welcome back, " + user.getUsername() + "!");
            } else {
                System.out.println("Invalid credentials. Please register first.");
                return; 
            }
        } else if (choice1 == 2) {
            System.out.print("Choose a username: ");
            String uname = sc.nextLine();
            System.out.print("Choose a password: ");
            String pass = sc.nextLine();

            userDAO.register(new User(0, uname, pass));
            user = userDAO.login(uname, pass);
            System.out.println("Account created. Welcome, " + user.getUsername() + "!");
        } else {
            System.out.println("Invalid choice. Exiting...");
            return;
        }
        while(true){
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Financial Summary");
            System.out.println("5. Update Transaction");
            System.out.println("6. Delete Transaction");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Enter income amount:");
                    double income=sc.nextDouble();
                    if(income <= 0){
                        System.out.println("amount must be greater than 0");
                        break;
                    }
                    System.out.println("\nChoose Income Category");
                    System.out.println("1. Salary");
                    System.out.println("2. Freelancing");
                    System.out.println("3. Business");
                    System.out.println("4. Rent");
                    System.out.println("5. Interest");
                    System.out.println("6. Other Income");
                    int incomeChoice=sc.nextInt();
                    String incomeCategory=switch (incomeChoice) {
                        case 1 -> "Salary";
                        case 2 -> "Freelancing";
                        case 3 -> "Business";
                        case 4 -> "Rent";
                        case 5 -> "Interest";
                        case 6 -> "Other Income";
                        default -> "Other";
                    };
                    transactionDAO.addTransaction(new Transaction(0, "income", income, incomeCategory), user.getId());
                    System.out.println("Income added successfully");
                    break;
                case 2:
                    System.out.print("Enter expense amount:");
                    double expense=sc.nextDouble();
                    if(expense <= 0) {
                    System.out.println("Amount must be greater than 0");
                    break;
                    }
                    System.out.print("\nchoose expense category");
                    System.out.println("1. Food");
                    System.out.println("2. Travel");
                    System.out.println("3. Shopping");
                    System.out.println("4. Bills");
                    System.out.println("5. Medical");
                    System.out.println("6. Entertainment");
                    System.out.println("7. Other Expense");
                    int expenseChoice = sc.nextInt();
                    String expenseCategory=switch (expenseChoice) {
                        case 1 -> "Food";
                        case 2 -> "Travel";
                        case 3 -> "Shopping";
                        case 4 -> "Bills";
                        case 5 -> "Medical";
                        case 6 -> "Entertainment";
                        case 7 -> "Other Expense";
                        default -> "Other";
                    };
                    transactionDAO.addTransaction(new Transaction(0, "expense", expense, expenseCategory), user.getId());
                    System.out.println("Expense added successfully");
                    break;
                case 3:
                   List<Transaction> list = transactionDAO.getAllTransactions(user.getId());
                    if (list.isEmpty()) {
                        System.out.println("No transactions found.");
                    } else {
                        list.forEach(System.out::println);
                    }
                    break;
                case 4:
                    List<Transaction> summaryList = transactionDAO.getAllTransactions(user.getId());
                    double totalIncome = 0;
                    double totalExpense = 0;
                    Map<String,Double> categoryTotals=new HashMap<>();
                    for (Transaction t : summaryList) {
                   if (t.getType().equalsIgnoreCase("income")) {
                    totalIncome += t.getAmount();
                  } else if (t.getType().equalsIgnoreCase("expense")) {
                    totalExpense += t.getAmount();
                  }
                  categoryTotals.put(t.getCategory(),categoryTotals.getOrDefault(t.getCategory(),0.0)+t.getAmount());
                  }
                    double balance = totalIncome - totalExpense;
                   System.out.println("\n===== Financial Summary =====");
                   System.out.println("Total Income: " + totalIncome);
                   System.out.println("Total Expense: " + totalExpense);
                   System.out.println("Balance: " + balance);
                    break;
                case 5:
                    List<Transaction> allTx = transactionDAO.getAllTransactions(user.getId());
                    System.out.println("\nYour Transactions:");
                    System.out.println("ID | Type | Amount | Category | Date");
                    for (Transaction t : allTx) {
                    System.out.println(t.getId() + " | " + t.getType() + " | " + 
                           t.getAmount() + " | " + t.getCategory() + " | " + t.getDate());
                    }
                     System.out.print("Enter transaction ID to update: ");
                     int updateId = sc.nextInt();
                     sc.nextLine(); // consume newline

                     System.out.println("Which field do you want to update?");
                     System.out.println("1. Amount");
                     System.out.println("2. Category");
                     System.out.println("3. Type");
                     int updateChoice = sc.nextInt();
                     sc.nextLine(); // consume newline

                       if (updateChoice == 1) {
                      System.out.print("Enter new amount: ");
                       double newAmount = sc.nextDouble();
                            sc.nextLine();
                           transactionDAO.updateTransactionAmount(updateId, newAmount);
                           System.out.println("Transaction amount updated successfully!");
                          } else if (updateChoice == 2) {
                              System.out.print("Enter new category: ");
                            String newCategory = sc.nextLine();
                         transactionDAO.updateTransactionCategory(updateId, newCategory);
                             System.out.println("Transaction category updated successfully!");
                            }
                            else if(updateChoice==3){
                                System.out.println("Enter new type");
                                String newType=sc.nextLine();
                                transactionDAO.updateTransactionType(updateId, newType);
                                System.out.println("Transaction type updated successfully!");
                            } 
                            else {
                           System.out.println("Invalid choice.");
                           }
                          break;
                case 6:
                            System.out.print("Enter transaction ID to delete: ");
                           int deleteId = sc.nextInt();
                            transactionDAO.deleteTransaction(deleteId);
                           System.out.println("Transaction deleted successfully!");
                                  break;

                case 7:
                    System.out.println("Thank you! Exiting...");
                    sc.close();
                    System.exit(0);
                    break;
                default:    
                    System.out.println("Invalid choice");
            }
        }
        
    }
}

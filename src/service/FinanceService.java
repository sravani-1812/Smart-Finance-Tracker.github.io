package service;
import model.Transaction;
import java.util.*;
public class FinanceService{
    private ArrayList<Transaction> transactions=new ArrayList<>();
    public void addTransaction(Transaction transaction){
        transactions.add(transaction);
    }
    public void showTransaction(){
        if(transactions.isEmpty()){
            System.out.println("No transaction found");
            return;
        }
        for(Transaction t:transactions){
            System.out.println(t);
        }
    }
    public double calculatetotalincome(){
        double totalincome=0;
        for(Transaction t:transactions){
            if(t.getType().equals("income")){
                totalincome=+t.getAmount();
            }
            }
        return totalincome;
    }
    public double calculateTotalExpense() {

        double totalExpense = 0;

        for(Transaction t : transactions) {

            if(t.getType().equals("expense")) {
                totalExpense += t.getAmount();
            }
        }

        return totalExpense;
    }

    public double calculateBalance() {

        return calculatetotalincome() - calculateTotalExpense();
    }

    public void showFinancialSummary() {

        System.out.println("\n===== Financial Summary =====");

        System.out.println("Total Income  : " +
                calculatetotalincome());

        System.out.println("Total Expense : " +
                calculateTotalExpense());

        System.out.println("Balance       : " +
                calculateBalance());
    }
}


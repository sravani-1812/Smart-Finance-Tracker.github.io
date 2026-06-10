package model;
import java.sql.Timestamp;
public class Transaction {
    private int id;
    private String type;
    private double amount;
    private String category;
    private Timestamp date; 
    public Transaction(int id,String type,double amount,String category){
        this.id=id;
        this.type=type;
        this.amount=amount;
        this.category=category;
    }
    public int getId(){
        return id;
    }
    public String getType(){
        return type;
    }
    public double getAmount(){
        return amount;
    }
    public String getCategory(){
        return category;
    }
    public Timestamp getDate() {
         return date;
    }
    @Override
     public String toString() {

        return "ID: " + id +
                " | Type: " + type +
                " | Amount: " + amount +
                " | Category: " + category;
    }
}

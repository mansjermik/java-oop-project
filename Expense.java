import java.util.*;
public class Expense {
    private String title;
    private double cost;
    private String description;
    private Date date;

    public Expense() {
        date = new Date();
        System.out.println("Expense added.");

    }

    public Expense(String title, double cost, String description) {
        this.title = title;
        this.cost = cost;
        this.description = description;
        date = new Date();
        System.out.println("Expense added.");

    }

    public Expense(Expense expense) {
        this.title = expense.title;
        this.cost = expense.cost;
        this.description = expense.description;
        date = new Date();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "\ntitle : " + title + ", cost : " + cost + ", description : " + description + ", date : " + date + "\n";
    }
    
    
}

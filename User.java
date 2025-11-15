import java.util.ArrayList;
import java.util.Scanner;
public class User {
    private String name;
    private String password;
    private Budget budget;
    private ArrayList<Expense> necessities;
    private ArrayList<Expense> other;


    Scanner sc = new Scanner(System.in);
    public User(String name, String password, Budget budget) {
        this.name = name;
        this.password = password;
        this.budget = budget;
        necessities = new ArrayList<>();
        other = new ArrayList<>();
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public Budget getBudget() {
        return budget;
    }


    public void setBudget(Budget budget) {
        this.budget = budget;
    }


    public void addNecessitiy(Expense expense) {
        necessities.add(expense);
        budget.newExpense(expense);
        System.out.println("Expense added Successfully");
    }


    public void removeNecessity() {
        System.out.println("Here are your current necessities Expenses : ");
        
        System.out.println("No.   Title");
        for (int i = 0; i < necessities.size(); i++) {
            System.out.println((i + 1) + ".  " + necessities.get(i).getTitle());
        }

        System.out.print("Enter the No of the expense to remove. ( 0 to cancel ) : ");
        int no = sc.nextInt();

        if (no < necessities.size() && no > 0) {
            budget.removeExpense(necessities.get(no-1));  // index is 1 less than the No...
            necessities.remove(no-1);
            System.out.println("Expense removed Succesfully.");
        }
        else
            System.out.println("Invalid No entered");

    }


    public void addOther(Expense expense) {
        other.add(expense);
        budget.newExpense(expense);
        System.out.println("Expense added Successfully");
    }


    public void removeOther(){
        System.out.println("Here are your current Other Expenses : ");

        System.out.println("No.   Title");
        for (int i = 0; i < other.size(); i++) {
            System.out.println((i + 1) + ".  " + other.get(i).getTitle());
        }

        System.out.print("Enter the No of the expense to remove. ( 0 to cancel ) : ");
        int no = sc.nextInt();

        if (no < other.size() && no > 0) {
            other.remove(no);
            System.out.println("Expense removed Succesfully.");
        }
        else
            System.out.println("Invalid No entered");

    }


    public double getNecessityTotal(){
        double total = 0;
        for(Expense e : necessities) {
            total += e.getCost();
        }
        return total;
    }

    
    public double getOtherTotal(){
        double total = 0;
        for(Expense e : other) {
            total += e.getCost();
        }
        return total;
    }

    public boolean checkPassword(String pass) {
        return this.password.equals(pass);
    }
    // cheak
}

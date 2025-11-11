public class Budget {
    private double initialBudget;
    private double remainingBudget;


    public Budget(double initialBudget) {
        this.initialBudget = initialBudget;
        this.remainingBudget = initialBudget;
    }


    public double getInitialBudget() {
        return initialBudget;
    }


    public void addBudget(double additional) {
        this.initialBudget += additional;
        this.remainingBudget += additional;
    }


    public double getRemainingBudget() {
        return remainingBudget;
    }


    public void newExpense(Expense e) {
        if (remainingBudget >= e.getCost()) {
            remainingBudget -= e.getCost();
        }
        else {
            System.out.println("You are excceding budget");
        }
    }

    public void removeExpense(Expense e) {
        remainingBudget += e.getCost();
    }
}

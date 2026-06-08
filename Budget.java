import java.util.ArrayList;
import java.util.List;

class Budget {
    int income;
    // TO DO : probably use an ArrayList instead
    BudgetCategory[] categories;

    public Budget(int monthlyIncome) {
        income = monthlyIncome;
        categories = new BudgetCategory[] {
            new BudgetCategory("needs", (int) (income *.5)),
            new BudgetCategory("wants" ,(int) (income * .3)),
            new BudgetCategory("savings", (int) (income *.2))
        };
    }

    void spend(Expense expense) {
        var category = this.categories[expense.categoryIndex];
        category.spend(expense.cost);
    }

//     int totalRemainingFunds() {
//         return needs + wants + savings;
//     }
}

class BudgetCategory {
    String name;
    int total;
    int current;

    public BudgetCategory(String name, int total) {
        this.name = name;
        this.total = total;
        this.current = total;
    }

    public int spend(int amt) {
        current -= amt;
        this.showStatus();
        return current;
    } 

    private void showStatus() {
        IO.println("\n----- " + this.name.toUpperCase() + " BUDGET STATUS ----- ");
        IO.println("STARTED WITH: $" + this.total);
        IO.println("REMAINING: $" + this.current);
        IO.println("PERCENT REMAINING: " + this.remainingPercent() + "% \n");
    }

    // TO DO : could move this to utilities to apply to total budget or categories
    private int remainingPercent() {
        return Math.round(((float) this.current / this.total) * 100);
    }
}

class Expense {
    String name;
    int cost;
    int categoryIndex;

    public Expense(String name, int cost, int categoryIndex) {
        this.name = name;
        this.cost = cost;
        this.categoryIndex = categoryIndex;
    }
}

void main() {
    var monthlyIncome = 1000;
    var budget = new Budget(monthlyIncome);
    var pizza = new Expense("pizza", 20, 1);
    IO.println("Buying a pizza for $" + pizza.cost);
    budget.spend(pizza);
}


class Budget {
    int income;
    int needs;
    int wants;
    int savings;

    public Budget(int monthlyIncome) {
        income = monthlyIncome;
        needs = (int) (income * .5);
        wants = (int) (income * .3);
        savings = (int) (income * .2);
    }

    void showFunds() {
        IO.println("\n----- TOTAL REMAINING: $" + totalRemainingFunds() + " ----- ");
        IO.println("NEEDS: $" + needs);
        IO.println("WANTS: $" + wants);
        IO.println("SAVINGS: $" + savings + "\n");
    }

    void spendWants(int amt) {
        wants -= amt;
    }

    void spendNeeds(int amt) {
        needs -= amt;
    }

    void spendSavings(int amt) {
        savings -= amt;
    }

    void needsStatus() {
        IO.println(remainingPercent(needs, needsBudget()) + "%");
    }

    void wantsStatus() {
        IO.println(remainingPercent(wants, wantsBudget()) + "%");
    }

    void savingsStatus() {
        IO.println(remainingPercent(savings, savingsBudget()) + "%");
    }

    int totalRemainingFunds() {
        return needs + wants + savings;
    }

    int remainingPercent(int current, float total) {
        return Math.round((current / total) * 100);
    }

    float needsBudget() {
        return (float) (income * .5);
    }

    float wantsBudget() {
        return (float) (income * .3);
    }

    float savingsBudget() {
        return (float) (income * .2);
    }
}

void main() {
    var budget = new Budget(1000);
    budget.showFunds();

    int costOfPizza = 20;
    IO.println("Buying a pizza for $" + costOfPizza);
    budget.spendWants(costOfPizza);

    budget.showFunds();
    budget.wantsStatus();
}
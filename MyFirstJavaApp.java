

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

    void spendWants(int amt) {
        wants -= amt;
    }

    void spendNeeds(int amt) {
        needs -= amt;
    }

    void spendSavings(int amt) {
        savings -= amt;
    }
}

void main() {
    var budget = new Budget(1000);
    IO.println("NEEDS: $" + budget.needs);
    IO.println("WANTS: $" + budget.wants);

    int costOfPizza = 20;
    IO.println("Buying a pizza for  $" + costOfPizza);
    budget.spendWants(costOfPizza);
    IO.println("WANTS: $" + budget.wants);
}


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
}

void main() {
    var budget = new Budget(1000);
    IO.println(budget.needs);
    IO.println(budget.wants);
}
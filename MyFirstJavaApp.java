

class Budget {
    int income;

    public Budget(int monthlyIncome) {
        income = monthlyIncome;
    }

    double needs() {
        return income * .5;
    }

    double wants() {
        return income * .3;
    }

    double savings() {
        return income * .2;
    }
}

void main() {
    var budget = new Budget(1000);
    IO.println(budget.needs());
}
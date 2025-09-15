public class Main {
    public static void main(String[] args) {
        // Hard-coded initial balance and interest rate
        double initialBalance = 7532.55;
        double annualInterestRate = 0.17;
        double monthlyInterestRate = annualInterestRate / 12;

        // Month 1
        double interestDueMonth1 = initialBalance * monthlyInterestRate;
        double balanceAfterMonth1 = initialBalance + interestDueMonth1;

        // Month 2
        double interestDueMonth2 = balanceAfterMonth1 * monthlyInterestRate;
        double balanceAfterMonth2 = balanceAfterMonth1 + interestDueMonth2;

        // Display results
        System.out.println("Initial credit card balance: $" + initialBalance);
        System.out.println("Interest due after one month: $" + interestDueMonth1);
        System.out.println("Balance after one month: $" + balanceAfterMonth1);
        System.out.println("Interest due after two months: $" + interestDueMonth2);
        System.out.println("Balance after two months: $" + balanceAfterMonth2);
    }
}
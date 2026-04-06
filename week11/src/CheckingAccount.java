
public class CheckingAccount extends Account {

    private double credit;

    public CheckingAccount() {
        super(0, "");
        this.credit = 0;
    }

    public CheckingAccount(double balance, String name, double credit) {
        super(balance, name);
        this.credit = credit;
    }

    public void setCredit(double credit) {
        if (credit > 0) {
            this.credit += credit;
        } else {
            System.out.println("Input number must be a positive integer.");
        }
    }

    public double getCredit() {
        return credit;
    }

    @Override
    public void withdraw(double a) throws WithdrawException {
        if ((this.getBalance() - a >= 0) & (a > 0)) {
            this.setBalance(this.getBalance() - a);
            System.out.println(a + " baht is withdrawn from " + name + " and your credit balance is " + this.credit + ".");
        } else if ((this.getBalance() - a + this.credit >= 0) & (a > 0)) {
            this.credit -= a;
            this.credit += this.getBalance();
            this.setBalance(0);
            System.out.println(a + " baht is withdrawn from " + name + " and your credit balance is " + this.credit + ".");
        } else if (a <= 0) {
            System.out.println("Input number must be a positive integer.");
        } else {
            throw new WithdrawException("Account " + this.getName() + "has not enough money.");
        }
    }

    public void withdraw(String a) throws WithdrawException {
        double amount = Double.parseDouble(a);
        if ((this.getBalance() - amount >= 0) & (amount > 0)) {
            this.setBalance(this.getBalance() - amount);
            System.out.println(a + " baht is withdrawn from " + name + " and your credit balance is " + this.credit + ".");
        } else if ((this.getBalance() - amount + this.credit >= 0) & (amount > 0)) {
            this.credit -= amount;
            this.credit += this.getBalance();
            this.setBalance(0);
            System.out.println(a + " baht is withdrawn from " + name + " and your credit balance is " + this.credit + ".");
        } else if (amount <= 0) {
            System.out.println("Input number must be a positive integer.");
        } else {
            throw new WithdrawException("Account " + this.getName() + "has not enough money.");
        }
    }

    @Override
    public String toString() {
        return "The " + this.getName() + " account has " + this.getBalance() + " baht and " + this.credit + " credits.";
    }
}


public class Customer {

    private String firstName;
    private String lastName;
    private Account acct[];
    private int numOfAccount;

    public Customer() {
        this("", "");
        acct = new Account[5];
    }

    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        acct = new Account[5];
    }

    public void addAccount(Account acct) {
        this.acct[numOfAccount] = acct;
        numOfAccount += 1;
    }

    public Account getAccount(int index) {
        return acct[index];
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getNumOfAccount() {
        return this.numOfAccount;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLastName() {
        return this.lastName;
    }

    @Override
    public String toString() {
        if (this.acct == null) {
            return this.firstName + " " + this.lastName + " doesn’t have account.";
        } else {
            return this.firstName + " " + this.lastName + " have " + this.numOfAccount + " accounts.";
        }
    }

    public boolean equals(Customer c) {
        if ((this.firstName.equals(c.firstName)) & (this.lastName.equals(c.lastName))) {
            return true;
        } else {
            return false;
        }
    }
}

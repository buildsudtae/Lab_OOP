
import java.util.*;

public class Customer2 {

    private String firstName;
    private String lastName;
    private ArrayList <Account> acct;
    private int numOfAccount;

    public Customer2() {
        this("", "");
        acct = new ArrayList();
    }

    public Customer2(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        acct = new ArrayList();
    }

    public void addAccount(Account acct) {
        this.acct.add(acct);
        numOfAccount += 1;
    }

    public Account getAccount(int index) {
        return this.acct.get(index);
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getNumOfAccount() {
        return this.acct.size();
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
        if ((this.firstName.equals(c.getFirstName())) & (this.lastName.equals(c.getLastName()))) {
            return true;
        } else {
            return false;
        }
    }
}

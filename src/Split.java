/** Represents money owed by one user to another user. */
public class Split {
    private double amount;
    private User creditor;
    private User debtor;

    /** Creates a split where debtor owes amount to creditor. */
    public Split(double amount, User creditor, User debtor) {
        this.amount = amount;
        this.creditor = creditor;
        this.debtor = debtor;
    }

    /** Returns amount owed. */
    public double getAmount() { return amount; }

    /** Returns the user who should receive money. */
    public User getCreditor() { return creditor; }

    /** Returns the user who should pay money. */
    public User getDebtor() { return debtor; }
}

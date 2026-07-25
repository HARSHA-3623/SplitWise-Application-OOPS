import java.util.List;

/** Base class for all types of expenses. */
public abstract class Expense {
    private String id;
    private String description;
    private double amount;
    private User paidBy;

    /** Creates an expense paid by one user. */
    public Expense(String id, String description, double amount, User paidBy) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.paidBy = paidBy;
    }

    /** Returns total expense amount. */
    public double getAmount() { return amount; }

    /** Returns the user who paid the expense. */
    public User getPaidBy() { return paidBy; }

    /** Creates splits based on the selected expense type. */
    public abstract List<Split> calculateSplits(List<User> participants, List<Double> values);
}

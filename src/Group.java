import java.util.ArrayList;
import java.util.List;

/** Represents a group containing members, expenses, and splits. */
public class Group {
    private String id;
    private String name;
    private List<User> members;
    private List<Expense> expenses;
    private List<Split> splits;

    /** Creates an empty group. */
    public Group(String id, String name) {
        this.id = id;
        this.name = name;
        members = new ArrayList<>();
        expenses = new ArrayList<>();
        splits = new ArrayList<>();
    }

    /** Returns group id. */
    public String getId() { return id; }

    /** Adds a user to this group. */
    public User addMember(User user) {
        members.add(user);
        return user;
    }

    /** Adds an expense and saves all splits created for that expense. */
    public Expense addExpense(Expense expense, List<User> participants, List<Double> values) {
        List<Split> expenseSplits = expense.calculateSplits(participants, values);
        splits.addAll(expenseSplits);
        expenses.add(expense);
        return expense;
    }

    /** Returns all splits created in this group. */
    public List<Split> getSplits() { return splits; }
}

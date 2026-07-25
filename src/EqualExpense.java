import java.util.ArrayList;
import java.util.List;

/** Splits an expense equally between all participants. */
public class EqualExpense extends Expense {
    /** Creates an equal expense. */
    public EqualExpense(String id, String description, double amount, User paidBy) {
        super(id, description, amount, paidBy);
    }

    /** Gives every participant the same share of the expense. */
    @Override
    public List<Split> calculateSplits(List<User> participants, List<Double> values) {
        List<Split> splits = new ArrayList<>();
        double share = getAmount() / participants.size();

        for (User participant : participants) {
            // The payer does not owe money to themselves.
            if (!participant.getId().equals(getPaidBy().getId())) {
                splits.add(new Split(share, getPaidBy(), participant));
            }
        }
        return splits;
    }
}

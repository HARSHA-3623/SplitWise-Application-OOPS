import java.util.ArrayList;
import java.util.List;

/** Splits an expense using exact amounts given for each participant. */
public class ExactAmountExpense extends Expense {
    /** Creates an exact amount expense. */
    public ExactAmountExpense(String id, String description, double amount, User paidBy) {
        super(id, description, amount, paidBy);
    }

    /** Creates a split using the matching amount from the values list. */
    @Override
    public List<Split> calculateSplits(List<User> participants, List<Double> values) {
        List<Split> splits = new ArrayList<>();

        for (int index = 0; index < participants.size(); index++) {
            User participant = participants.get(index);
            if (!participant.getId().equals(getPaidBy().getId())) {
                splits.add(new Split(values.get(index), getPaidBy(), participant));
            }
        }
        return splits;
    }
}

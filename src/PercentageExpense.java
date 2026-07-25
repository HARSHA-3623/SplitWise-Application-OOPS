import java.util.ArrayList;
import java.util.List;

/** Splits an expense using a percentage for each participant. */
public class PercentageExpense extends Expense {
    /** Creates a percentage expense. */
    public PercentageExpense(String id, String description, double amount, User paidBy) {
        super(id, description, amount, paidBy);
    }

    /** Converts each percentage into an amount and creates the splits. */
    @Override
    public List<Split> calculateSplits(List<User> participants, List<Double> values) {
        List<Split> splits = new ArrayList<>();

        for (int index = 0; index < participants.size(); index++) {
            User participant = participants.get(index);
            double percentage = values.get(index);
            double share = getAmount() * percentage / 100;

            if (!participant.getId().equals(getPaidBy().getId())) {
                splits.add(new Split(share, getPaidBy(), participant));
            }
        }
        return splits;
    }
}

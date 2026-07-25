import java.util.List;

/** Runs a simple example of the Splitwise flow. */
public class Main {
    /** Creates users and a group, adds an expense, and displays balances. */
    public static void main(String[] args) {
        SplitWise splitWise = new SplitWise();

        // Step 1: Create users.
        User harsh = splitWise.createUser("u1", "Harsh");
        User rahul = splitWise.createUser("u2", "Rahul");
        User kiran = splitWise.createUser("u3", "Kiran");

        // Step 2: Create a group and add members.
        Group tripGroup = splitWise.createGroup("g1", "Goa Trip");
        tripGroup.addMember(harsh);
        tripGroup.addMember(rahul);
        tripGroup.addMember(kiran);

        // Step 3: Harsh pays 900 and the three users split it equally.
        Expense dinner = new EqualExpense("e1", "Dinner", 900, harsh);
        tripGroup.addExpense(dinner, List.of(harsh, rahul, kiran), List.of());

        // Step 4: Rahul pays 600 for tickets. Each participant's exact share is supplied.
        Expense tickets = new ExactAmountExpense("e2", "Tickets", 600, rahul);
        tripGroup.addExpense(tickets, List.of(harsh, rahul, kiran), List.of(250.0, 150.0, 200.0));

        // Step 5: Kiran pays 1,000 for the hotel. The shares are percentage-based.
        Expense hotel = new PercentageExpense("e3", "Hotel", 1000, kiran);
        tripGroup.addExpense(hotel, List.of(harsh, rahul, kiran), List.of(40.0, 35.0, 25.0));

        // Step 6: Display final balances. Positive means the user should get money back.
        System.out.println("Harsh balance: " + splitWise.getOverallBalance(harsh));
        System.out.println("Rahul balance: " + splitWise.getOverallBalance(rahul));
        System.out.println("Kiran balance: " + splitWise.getOverallBalance(kiran));
    }
}

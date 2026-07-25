import java.util.HashMap;
import java.util.Map;

/** Main class that manages users, groups, and balances. */
public class SplitWise {
    // Stores users using: user id -> User object.
    Map<String, User> users = new HashMap<>();

    // Stores groups using: group id -> Group object.
    Map<String, Group> groups = new HashMap<>();

    /** Creates a user and stores it in the application. */
    public User createUser(String id, String name) {
        User user = new User(id, name);
        users.put(user.getId(), user);
        return user;
    }

    /** Creates a group and stores it in the application. */
    public Group createGroup(String id, String name) {
        Group group = new Group(id, name);
        groups.put(group.getId(), group);
        return group;
    }

    /** Returns the total balance of a user across all groups. */
    public double getOverallBalance(User user) {
        double balance = 0.0;

        for (Group group : groups.values()) {
            for (Split split : group.getSplits()) {
                if (user.getId().equals(split.getCreditor().getId())) {
                    balance += split.getAmount();
                }
                if (user.getId().equals(split.getDebtor().getId())) {
                    balance -= split.getAmount();
                }
            }
        }
        return balance;
    }
}

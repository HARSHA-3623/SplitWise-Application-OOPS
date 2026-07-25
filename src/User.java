/** Represents one user of the Splitwise application. */
public class User {
    private String id;
    private String name;

    /** Creates a user with id and name. */
    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /** Returns user id. */
    public String getId() { return id; }
}

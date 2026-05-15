package repopsitoy;
import mode1.User;

import java.util.*;

public class UserRepository {
    private Map<Integer, User> users = new HashMap<>();

    public void addUser(int id, User user) {
        users.put(id, user);
    }

    public User getUser(int id) {
        return users.get(id);
    }
}

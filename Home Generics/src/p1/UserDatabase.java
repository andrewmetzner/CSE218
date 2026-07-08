package p1;

import java.util.ArrayList;
import java.util.List;

public class UserDatabase<T extends Login<?, ?>> {

    private List<T> users = new ArrayList<>();

    public void addUser(T user) {
        users.add(user);
    }

    public List<T> getUsers() {
        return users;
    }

    public <U, P> boolean authenticate(U username, P credential) {
        for (T user : users) {
            if (user.getUser().equals(username) &&
                user.getCred().equals(credential)) {
                return true;
            }
        }
        return false;
    }
}
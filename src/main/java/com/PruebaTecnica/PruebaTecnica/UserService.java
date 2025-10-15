package com.PruebaTecnica.PruebaTecnica;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {
    private final Map<String, User> users = new LinkedHashMap<>();

    public synchronized boolean addUser(User user) {
        if (users.containsKey(user.getEmail())) {
            return false;
        }
        users.put(user.getEmail(), user);
        return true;
    }
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
}

package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {

    private final Map<Long, User> userDatabase = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public UserRepository() {
        // Initialize with some sample data
        save(new User(1L, "Vishnu priya", "hello"));
        save(new User(2L, "Jane Smith", "jane.smith@example.com"));
        save(new User(3L, "Bob Johnson", "bob.johnson@example.com"));
    }

    public List<User> findAll() {
        return new ArrayList<>(userDatabase.values());
    }

    public User findById(Long id) {
        return userDatabase.get(id);
    }

    public List<User> findByNameContaining(String name) {
        List<User> result = new ArrayList<>();
        for (User user : userDatabase.values()) {
            if (user.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(user);
            }
        }
        return result;
    }

    public List<User> findByEmailContaining(String email) {
        List<User> result = new ArrayList<>();
        for (User user : userDatabase.values()) {
            if (user.getEmail().toLowerCase().contains(email.toLowerCase())) {
                result.add(user);
            }
        }
        return result;
    }

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.incrementAndGet());
        }
        userDatabase.put(user.getId(), user);
        return user;
    }

    public void deleteById(Long id) {
        userDatabase.remove(id);
    }

    public boolean existsById(Long id) {
        return userDatabase.containsKey(id);
    }
}


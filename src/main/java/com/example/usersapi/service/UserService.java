package com.example.usersapi.service;

import com.example.usersapi.dto.UserRequest;
import com.example.usersapi.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {

    private final ConcurrentHashMap<Long, User> storage = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public User create(UserRequest req) {
        long id = seq.incrementAndGet();
        User.Profile profile = null;
        if (req.getProfile() != null) {
            profile = new User.Profile(req.getProfile().getAge(), req.getProfile().getCity());
        }
        User user = new User(id, req.getName(), req.getEmail(), profile);
        storage.put(id, user);
        return user;
    }

    public Optional<User> update(Long id, UserRequest req) {
        if (!storage.containsKey(id)) return Optional.empty();

        User.Profile profile = null;
        if (req.getProfile() != null) {
            profile = new User.Profile(req.getProfile().getAge(), req.getProfile().getCity());
        }
        User updated = new User(id, req.getName(), req.getEmail(), profile);
        storage.put(id, updated);
        return Optional.of(updated);
    }

    public boolean delete(Long id) {
        return storage.remove(id) != null;
    }
}

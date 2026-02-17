package com.example.homeworkrest.repository;

import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class UserRepository {

    private final List<User> users = Arrays.asList(
            new User("admin", "admin123", Arrays.asList(Authorities.READ, Authorities.WRITE, Authorities.DELETE)),
            new User("user", "user123", Arrays.asList(Authorities.READ))
    );

    public List<Authorities> getUserAuthorities(String user, String password) {
        return users.stream()
                .filter(u -> u.getUsername().equals(user) && u.getPassword().equals(password))
                .findFirst()
                .map(User::getAuthorities)
                .orElse(List.of());
    }

    private static class User {
        private final String username;
        private final String password;
        private final List<Authorities> authorities;

        public User(String username, String password, List<Authorities> authorities) {
            this.username = username;
            this.password = password;
            this.authorities = authorities;
        }

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }

        public List<Authorities> getAuthorities() {
            return authorities;
        }
    }
}
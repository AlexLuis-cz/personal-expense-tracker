package org.services;

import org.exceptions.UserCreateException;
import org.exceptions.UserNotFoundedException;
import org.models.SaveUser;
import org.models.User;
import org.repository.UserRepository;

public class AuthService implements SaveUser {

    public User createAccount(String email, String password, double limitMonth) {
        if (!UserRepository.getUserList().isEmpty()) {
            for (User user : UserRepository.getUserList()) {
                if (user.getEmail().equals(email)) {
                    throw new UserCreateException("This email address is already in use.");
                }
            }
        }

        //creat user and add User repository
        User user = new User(email, password, limitMonth);
        addDT(user);

        return user;
    }

    public User loginAccount(String email, String password) {
        for (User user : UserRepository.getUserList()) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return user;
            }
        }
        throw new UserNotFoundedException("Invalid email or password.");
    }

    public static void verifyEmail(String email) {
        for (char checkAt : email.toCharArray()) {
            if (checkAt == '@') {
                return;
            }
        }

        throw new IllegalArgumentException("Enter a valid email address.");
    }

    public static void verifyPassword(String password) {
        byte passwordLengthAccept = 8;

        if (password.length() < passwordLengthAccept)
            throw new IllegalArgumentException("The password must be at least 8 characters long.");
    }

    @Override
    public void addDT(User user) {
        UserRepository.addUser(user);
    }
}

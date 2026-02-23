package com.akraftzenk.springboard.security;

import com.akraftzenk.springboard.model.User;
import com.akraftzenk.springboard.repository.UserRepository;

public class UserService {
    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // TODO: Verify safety. This result should never make it's way to the client directly.
    public String getUsernameFromEmail(String email) {
        User thisUser = userRepository.findUserByEmail(email);

        if (thisUser != null) {
            return thisUser.getUsername();
        }

        return null;
    }
}

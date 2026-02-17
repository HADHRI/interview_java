package com.interview.challenges;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;

/**
 * CANDIDATE CHALLENGE
 * 
 * Context: We have a Service that processes user registration.
 * 
 * QUESTIONS:
 * 1. Analyze the `registerUser` method.
 * 2. Will `saveUser` run in a transaction?
 * 3. Will `sendWelcomeEmail` run in a transaction?
 * 4. Spec scenario: `sendWelcomeEmail` throws an IOException. Will `saveUser`
 * be rolled back?
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final EmailService emailService;

    public UserService(UserRepository userRepository, EmailService emailService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    // Entry point
    public void registerUser(String username) throws IOException {
        System.out.println("Starting registration...");

        saveUser(username);

        sendWelcomeEmail(username);
    }

    @Transactional
    public void saveUser(String username) {
        userRepository.save(new User(username));
    }

    @Transactional
    private void sendWelcomeEmail(String username) throws IOException {
        if (emailService.isDown()) {
            throw new IOException("Mail server unreachable");
        }
        emailService.send(username);
    }
}

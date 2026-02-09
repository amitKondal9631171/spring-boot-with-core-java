package com.learning.service.impl;

import com.learning.entity.oneToone.Profile;
import com.learning.entity.oneToone.User;
import com.learning.repository.impl.ProfileRepository;
import com.learning.repository.impl.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepo;
    private final ProfileRepository profileRepo;

    public UserService(UserRepository userRepo, ProfileRepository profileRepo) {
        this.userRepo = userRepo;
        this.profileRepo = profileRepo;
    }

    // Create user with profile
    public User createUser(String name, Profile profile) {
        User user = User.builder().name(name).profile(profile).build();
        return userRepo.save(user); // Cascade saves profile automatically
    }

    // Get user by id
    @Transactional(readOnly = true)
    public Optional<User> getUser(Long id) {
        return userRepo.findById(id);
    }

    // Update profile of a user
    public User updateProfile(Long userId, Profile newProfile) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setProfile(newProfile);
        return userRepo.save(user); // Cascade updates profile
    }

    // Delete user (profile will also be deleted due to cascade)
    public void deleteUser(Long userId) {
        userRepo.deleteById(userId);
    }
}

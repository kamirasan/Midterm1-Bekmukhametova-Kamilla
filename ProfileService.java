package com.example.midterm.service;

import com.example.midterm.entity.Profile;
import com.example.midterm.entity.User;
import com.example.midterm.exception.NotFoundException;
import com.example.midterm.repository.ProfileRepository;
import com.example.midterm.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public ProfileService(ProfileRepository profileRepository, UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }


    public List<Profile> getAll() {
        return profileRepository.findAll();
    }


    public Profile getById(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Profile not found with id: " + id));
    }


    public Profile create(Long userId, Profile profile) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + userId));
        profile.setUser(user);
        return profileRepository.save(profile);
    }


    public Profile update(Long id, Profile updatedProfile) {
        Profile profile = getById(id);
        profile.setPhone(updatedProfile.getPhone());
        profile.setBio(updatedProfile.getBio());
        return profileRepository.save(profile);
    }


    public void delete(Long id) {
        getById(id);
        profileRepository.deleteById(id);
    }
}

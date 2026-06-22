package com.jpa.jpademo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //yaha controller call karega
    public UserClassSpringBoot createUser(UserClassSpringBoot user) {
        return userRepository.save(user);
    }

    public List<UserClassSpringBoot> getAllUsers() {
        return userRepository.findAll();
    }

    public UserClassSpringBoot getUserbyId(Long id) {
        return userRepository.findById(id).get();
    }

    public UserClassSpringBoot updateUser(Long id, UserClassSpringBoot user) {
        UserClassSpringBoot existingUser =
                userRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setName(user.getName());

        return userRepository.save(existingUser);
    }

    public String deleteUserById(Long id) {
        userRepository.deleteById(id);
        return "User with id " + id + " was deleted";
    }
}

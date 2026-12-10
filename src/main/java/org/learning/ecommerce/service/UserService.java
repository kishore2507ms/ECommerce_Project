package org.learning.ecommerce.service;

import lombok.AllArgsConstructor;
import org.learning.ecommerce.entities.User;
import org.learning.ecommerce.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@AllArgsConstructor
public class UserService {

    @Autowired
    private final UserRepo userRepo;

//    private List<User> userList = new ArrayList<>();

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public void createUser(User user){
        //userList.add(user);
        //return userList;
        userRepo.save(user);

    }

    public Optional<User> getUserById(Long id) {
        return userRepo.findById(id);
    }

    public boolean updateUser(Long id, User updatedUser){
        return userRepo.findById(id)
                .map(existingUser -> {
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    userRepo.save(existingUser);
                    return true;
                }).orElse(false);

    }
}

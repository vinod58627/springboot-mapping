package com.sprbt.services;

import com.sprbt.entity.AddressEntity;
import com.sprbt.entity.UserEntity;
import com.sprbt.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserEntity saveUser(UserEntity student) {
        return userRepository.save(student);
    }

    public List<UserEntity> getUsers() {
        return userRepository.findAll();
    }

    public String deleteUser(Integer id) {
        String msg;
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            msg = "User Deleted Succesfully";
        } else {
            msg = "No user Found";
        }
        return msg;
    }
}

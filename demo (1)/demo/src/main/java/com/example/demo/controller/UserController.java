package com.example.demo.controller;

import com.example.demo.repository.model.UserEntity;
import com.example.demo.repository.model.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserInfo>> getUsers() {
        List<UserEntity> users = userRepository.findAll();
        List<UserInfo> resultUsers = new ArrayList<>();
        for (UserEntity user : users) {
            resultUsers.add(new UserInfo(user.getFirstName(), user.getLastName()));
        }

        return ResponseEntity.ok(resultUsers);
    }

    @PostMapping("/users")
    public ResponseEntity<UserInfo> createUser(@RequestBody UserInfo userInfo) {
        userRepository.save(new UserEntity(userInfo.getFirstName(), userInfo.getLastName()));
        return ResponseEntity.ok(new UserInfo(userInfo.getFirstName(), userInfo.getLastName()));

    }

    @DeleteMapping("/users")
    public ResponseEntity<Void> deleteUser() {
        userRepository.deleteAll();
        return ResponseEntity.ok().build();
    }



    @PutMapping("/users/lastname")
    public ResponseEntity<List<UserInfo>> setLastNames(){
        List<UserInfo> resultUsers = new ArrayList<>();
        List<UserEntity> users = userRepository.findAll();
        for(UserEntity i : users){
            i.setLastName("Guryanov");
            userRepository.save(i);
            resultUsers.add(new UserInfo(i.getFirstName(), i.getLastName()));
        }
        return ResponseEntity.ok(resultUsers);
    }
    @PutMapping("/users/firstname")
    public ResponseEntity<List<UserInfo>> setFirstNames(){
        List<UserInfo> resultUsers = new ArrayList<>();
        List<UserEntity> users = userRepository.findAll();
        for(UserEntity i : users){
            i.setFirstName("Timofey");
            userRepository.save(i);
            resultUsers.add(new UserInfo(i.getFirstName(), i.getLastName()));
        }
        return ResponseEntity.ok(resultUsers);
    }
    @DeleteMapping("/users/delete/even")
    public ResponseEntity<List<UserInfo>> deleteEvenId(){
        List<UserInfo> resultUsers = new ArrayList<>();
        List<UserEntity> users = userRepository.findAll();
        for(UserEntity i : users){
            if(i.getId()%2==0){
                userRepository.delete(i);
            } else{
                resultUsers.add(new UserInfo(i.getFirstName(), i.getLastName()));
            }
        }
        return ResponseEntity.ok(resultUsers);
    }
}

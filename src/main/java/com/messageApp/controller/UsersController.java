package com.messageApp.controller;

import com.messageApp.entity.Users;
import com.messageApp.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@CrossOrigin(maxAge =  3600)
@RestController
public class UsersController {
    @Autowired
    private UsersService usersService;

    @GetMapping("/users")
    public ResponseEntity<List<Users>> getAllUsers(){
        return ResponseEntity.ok(usersService.getAllUsers());
    }

    @GetMapping("/users/{id_user}")
    public ResponseEntity<Users> getUserById(@PathVariable(value="id_user") Long id_user){
        return ResponseEntity.ok(usersService.getUsersById(id_user));
    }

    @PostMapping("/users")
    public ResponseEntity<Users> createUser(@RequestBody Users users){
        return ResponseEntity.ok(usersService.addUsers(users));
    }

    @PatchMapping("/users/{id_user}")
    public ResponseEntity<Users> updateUser(@RequestBody Users users, @PathVariable(value="id_user") Long id_user){
        Users empObj = usersService.getUsersById(id_user);
        if (empObj!=null){
            empObj.setUsername(users.getUsername());
            empObj.setPassword(users.getPassword());
            empObj.setService(users.getService());
            empObj.setIs_admin(users.getIs_admin());
        }
        return ResponseEntity.ok(usersService.updateUsers(empObj));
    }

    @DeleteMapping("/users/{id_user}")
    public ResponseEntity<String> updateUser(@PathVariable(value="id_user") Long id_user){
        Users empObj=usersService.getUsersById(id_user);
        String deleteMsg=null;
        if (empObj!=null){
            deleteMsg=usersService.deleteUsers(empObj);
        }
        return ResponseEntity.ok(deleteMsg);
    }

}

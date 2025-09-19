package com.messageApp.service;

import java.util.List;
import com.messageApp.entity.Users;

public interface UsersService {
    List<Users> getAllUsers();
    Users getUsersById(Long id_user);
    Users addUsers(Users users);
    Users updateUsers(Users users);
    String deleteUsers(Users users);
}

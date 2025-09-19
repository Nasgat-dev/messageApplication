package com.messageApp.service;

import com.messageApp.entity.Users;
import com.messageApp.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersServiceImpl implements UsersService{

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public List<Users> getAllUsers() {
        return (List<Users>) usersRepository.findAll();
    }

    @Override
    public Users getUsersById(Long id_user) {
        return usersRepository.findById(id_user).get();
    }

    @Override
    public Users addUsers(Users users) {
        return usersRepository.save(users);
    }

    @Override
    public Users updateUsers(Users users) {
        return usersRepository.save(users);
    }

    @Override
    public String deleteUsers(Users users) {
        usersRepository.delete(users);
        return "user is deleted Successfully for id_user"+users.getId_user();
    }
}

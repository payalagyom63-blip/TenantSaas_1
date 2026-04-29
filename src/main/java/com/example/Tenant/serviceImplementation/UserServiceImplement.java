package com.example.Tenant.serviceImplementation;

import com.example.Tenant.Entity.User;
import com.example.Tenant.repository.UserRepository;
import com.example.Tenant.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImplement implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public Long saveUser(User user){
        User id = userRepository.save(user);
        return id.getUser_id();
    }

}

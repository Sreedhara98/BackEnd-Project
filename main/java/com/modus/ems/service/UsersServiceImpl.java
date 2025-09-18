package com.modus.ems.service;

import com.modus.ems.model.Users;
import com.modus.ems.repository.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsersServiceImpl implements UsersService{

    @Autowired
    private UsersRepo repo;

    @Override
    public Users saveUsers(Users u) {
        if(repo.count()==0) {
            return repo.save(u);
        }else{
            throw  new RuntimeException("Admin Already Present");
        }
    }
}

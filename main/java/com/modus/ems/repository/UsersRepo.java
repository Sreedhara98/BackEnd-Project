package com.modus.ems.repository;

import com.modus.ems.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepo extends JpaRepository<Users,Integer> {

//    public Users findByEmailAndPassword(String email,String password);
}

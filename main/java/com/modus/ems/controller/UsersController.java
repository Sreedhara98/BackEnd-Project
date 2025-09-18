package com.modus.ems.controller;

import com.modus.ems.model.EmployeeProfiles;
import com.modus.ems.model.Users;
import com.modus.ems.repository.EmployeeProfileRepo;
import com.modus.ems.repository.UsersRepo;
import com.modus.ems.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UsersController {
    @Autowired
    private UsersService us;
    @Autowired
    private UsersRepo urepo;
    @Autowired
    private EmployeeProfileRepo erepo;


    @PostMapping("/register")
    public ResponseEntity<?> saveUser(@RequestBody Users users){
try{
    us.saveUsers(users);
    return ResponseEntity.ok(Map.of("status","200","message","registered successfully"));
}catch (RuntimeException e){
    return ResponseEntity.badRequest().body(Map.of("status","400","message","user already exits"));
}
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUsers(@RequestBody EmployeeProfiles emp){
        Users u =urepo.findById(1).orElseThrow(()-> new RuntimeException("admin is not there"));
        EmployeeProfiles e = new EmployeeProfiles();
        e.setUsers(u);
        erepo.save(emp);
        return ResponseEntity.ok(Map.of("status","200","message","registered successfully"));
    }
}

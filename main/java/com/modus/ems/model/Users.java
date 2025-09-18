package com.modus.ems.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;


@Entity
@Data
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String username;
    private String password;
    private String email;
    private boolean enabled =true;
    private LocalDateTime r_cre_time =LocalDateTime.now();
    private String r_created_by;
    private String r_modified_by;
    @OneToOne(mappedBy = "users",cascade = CascadeType.ALL)
    @JsonManagedReference
    private EmployeeProfiles employeeProfiles;
}

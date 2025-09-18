package com.modus.ems.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class EmployeeProfiles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String first_name;
    private String last_name;
    private String department;
    private String designation;
    private String phone_number;
    private String address;
    private LocalDateTime r_cre_time =LocalDateTime.now();
    private String r_created_by;
    private LocalDateTime r_mod_time;
    private String r_modified_by;
    @OneToOne(cascade = CascadeType.ALL)
    @JsonBackReference
    @JoinColumn(name = "admin_id",referencedColumnName = "id")
    private Users users;
}

package com.modus.ems.repository;

import com.modus.ems.model.EmployeeProfiles;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeProfileRepo extends JpaRepository<EmployeeProfiles,Long> {
}

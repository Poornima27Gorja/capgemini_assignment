package com.lpu.employeeApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.employeeApp.Entity.Company;
@Repository
public interface CompanyRepo extends JpaRepository<Company, Integer>{
	
}
package com.gt.Day25Spring9.repo;

import com.gt.Day25Spring9.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface EmployeeCrudRepository extends CrudRepository<Employee, Long> , JpaRepository<Employee, Long> {
}

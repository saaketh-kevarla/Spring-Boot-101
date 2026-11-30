package com.hailspring.cruddemo.dao;

import com.hailspring.cruddemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


//extending this repository to JpaRepository, with values of Entity Type and Primary key
//@RepositoryRestResource(path="members")
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    //that's it.. no need to write any code.

}

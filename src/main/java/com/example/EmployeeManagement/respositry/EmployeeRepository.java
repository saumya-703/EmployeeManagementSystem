package com.example.EmployeeManagement.respositry;

import com.example.EmployeeManagement.DTO.response.EmployeeResponseDTO;
import com.example.EmployeeManagement.entity.Employee;
import org.hibernate.internal.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    void save();
    void delete();
    Optional<Employee> findbyId();
}

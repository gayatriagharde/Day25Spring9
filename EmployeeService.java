package com.gt.Day25Spring9.service;

import com.gt.Day25Spring9.entity.Employee;
import com.gt.Day25Spring9.repo.EmployeeCrudRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeService
{
    private final EmployeeCrudRepository repository;

    public Employee create(Employee employee) {
        return repository.save(employee);
    }

    public Employee update(Long id, Employee updatedEmployee) {
        Employee existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Employee not found with id: " + id));

        existing.setName(updatedEmployee.getName());
        existing.setDepartment(updatedEmployee.getDepartment());
        existing.setSalary(updatedEmployee.getSalary());

        return repository.save(existing);
    }

    public Employee getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Employee not found with id: " + id));
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Employee not found with id: " + id);
        }
        repository.deleteById(id);
    }
}

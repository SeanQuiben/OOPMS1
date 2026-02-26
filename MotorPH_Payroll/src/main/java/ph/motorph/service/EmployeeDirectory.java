/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.service;

import java.util.List;
import java.util.Optional;
import ph.motorph.dao.EmployeeRepository;
import ph.motorph.model.employee.Employee;

public class EmployeeDirectory {

    private final EmployeeRepository repository;

    public EmployeeDirectory(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Optional<Employee> findEmployee(int employeeNumber) {
        return repository.findById(employeeNumber);
    }

    public Employee getEmployee(int employeeNumber) {
        return repository.findById(employeeNumber).orElse(null);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public void saveEmployee(Employee employee) {
        repository.save(employee);
    }

    public void deleteEmployee(int employeeNumber) {
        repository.deleteById(employeeNumber);
    }
}

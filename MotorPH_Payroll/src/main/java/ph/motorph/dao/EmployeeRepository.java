/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.dao;

import java.util.List;
import java.util.Optional;
import ph.motorph.model.employee.Employee;

public interface EmployeeRepository {
    Optional<Employee> findById(int employeeNumber);
    List<Employee> findAll();
    void save(Employee employee);
    void deleteById(int employeeNumber);
}

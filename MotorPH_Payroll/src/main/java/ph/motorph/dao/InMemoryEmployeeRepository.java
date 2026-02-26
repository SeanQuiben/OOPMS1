/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import ph.motorph.model.employee.Employee;

public class InMemoryEmployeeRepository implements EmployeeRepository {

    private final Map<Integer, Employee> store = new HashMap<>();

    @Override
    public Optional<Employee> findById(int employeeNumber) {
        return Optional.ofNullable(store.get(employeeNumber));
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void save(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        store.put(employee.getEmployeeNumber(), employee);
    }

    @Override
    public void deleteById(int employeeNumber) {
        store.remove(employeeNumber);
    }
}

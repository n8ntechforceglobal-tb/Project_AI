
package com.company.management.service;

import com.company.management.entity.Employee;
import java.util.List;

public interface EmployeeService {
    Employee save(Employee emp);
    List<Employee> getAll();
}

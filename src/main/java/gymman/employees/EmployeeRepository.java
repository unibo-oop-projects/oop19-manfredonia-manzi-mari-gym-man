package gymman.employees;

import java.util.List;

import gymman.common.Repository;

public interface EmployeeRepository extends Repository<Employee> {
    List<Employee> searchByName(String name);
}

package gymman.employees;

import java.util.Date;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;

public class Employee extends BaseEntity {
    @Getter private String firstname;
    @Getter private String lastname;
    @Getter private Date birthdate;
    @Getter private String fiscalCode;
    @Getter private String address;
    @Getter private String phone;

    private Employee() { }

    @Builder
    public static Employee of(
        String id,
        String firstname,
        String lastname,
        Date birthdate,
        String fiscalCode,
        String address,
        String phone
    ) {
        Employee employee = new Employee();

        if (id != null) {
            employee.id = id;
        }

        employee.firstname = firstname;
        employee.lastname = lastname;
        employee.birthdate = birthdate;
        employee.fiscalCode = fiscalCode;
        employee.address = address;
        employee.phone = phone;

        return employee;
    }
}

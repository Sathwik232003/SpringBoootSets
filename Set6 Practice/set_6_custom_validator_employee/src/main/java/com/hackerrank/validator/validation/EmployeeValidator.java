
package com.hackerrank.validator.validation;

import com.hackerrank.validator.model.Employee;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.util.regex.Pattern;

public class EmployeeValidator implements Validator {

    private static final String DATE_PATTERN = "^\\d{4}-\\d{2}-\\d{2}$";

    @Override
    public boolean supports(Class<?> clazz) {
        return Employee.class.isAssignableFrom(clazz);
    }

    
    
    
    
@Override
public void validate(Object employeeObject, Errors errors) {
    Employee emp = (Employee) employeeObject;

    // 1. fullName validation
    if (emp.getFullName() == null || emp.getFullName().trim().isEmpty()) {
        errors.rejectValue("fullName", "fullName.empty", "The fullName is a mandatory field");
    }

    // 2. mobileNumber validation (long type)
    if(emp.getMobileNumber()==null) {
    	 errors.rejectValue("mobileNumber", "mobileNumber.empty", "The mobileNumber is a mandatory field");
    }
    else if (!(emp.getMobileNumber() >1000000000L && emp.getMobileNumber() < 9999999999L)) {
        errors.rejectValue("mobileNumber", "mobileNumber.invalid", "The mobileNumber is a mandatory field");
    }

    // 3. emailId validation
    if (emp.getEmailId() == null || emp.getEmailId().trim().isEmpty()) {
        errors.rejectValue("emailId", "emailId.empty", "The emailId is a mandatory field");
    } else if (!emp.getEmailId().contains("@")) {
        errors.rejectValue("emailId", "emailId.invalid", "The emailId should be in a valid email format");
    }

    // 4. dateOfBirth validation
    if (emp.getDateOfBirth() == null || emp.getDateOfBirth().trim().isEmpty()) {
        errors.rejectValue("dateOfBirth", "dateOfBirth.empty", "The dateOfBirth is a mandatory field");
    } else if (!emp.getDateOfBirth().matches(DATE_PATTERN)) {
        errors.rejectValue("dateOfBirth", "dateOfBirth.invalid", "The dateOfBirth should be in YYYY-MM-DD format");
    }
 }

}

package edu.neu.recruitment.model.employee;

import edu.neu.recruitment.model.person.Employee;
import edu.neu.recruitment.model.department.Department;

public class HiringManager extends Employee {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public HiringManager(String aPersonId, String aName, String aEmail, String aEmployeeId, String aDepartmentName, Department aDepartment) {
        super(aPersonId, aName, aEmail, aEmployeeId, aDepartmentName, aDepartment);
    }

    //------------------------
    // INTERFACE
    //------------------------

    public void delete() {
        super.delete();
    }

    public void approvesHiring() {
        // Implementation needed
    }

    public void setRequirements() {
        // Implementation needed
    }
}

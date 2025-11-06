package edu.neu.recruitment.model.person;

import edu.neu.recruitment.model.department.Department;

public class Employee extends Person {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Employee Attributes
    private String employeeId;
    private String departmentName;

    //Employee Associations
    private Department department;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Employee(String aPersonId, String aName, String aEmail, String aEmployeeId, String aDepartmentName, Department aDepartment) {
        super(aPersonId, aName, aEmail);
        employeeId = aEmployeeId;
        departmentName = aDepartmentName;
        boolean didAddDepartment = setDepartment(aDepartment);
        if (!didAddDepartment) {
            throw new RuntimeException("Unable to create employee due to department. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
        }
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setEmployeeId(String aEmployeeId) {
        boolean wasSet = false;
        employeeId = aEmployeeId;
        wasSet = true;
        return wasSet;
    }

    public boolean setDepartmentName(String aDepartmentName) {
        boolean wasSet = false;
        departmentName = aDepartmentName;
        wasSet = true;
        return wasSet;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    /* Code from template association_GetOne */
    public Department getDepartment() {
        return department;
    }

    /* Code from template association_SetOneToMany */
    public boolean setDepartment(Department aDepartment) {
        boolean wasSet = false;
        if (aDepartment == null) {
            return wasSet;
        }

        Department existingDepartment = department;
        department = aDepartment;
        if (existingDepartment != null && !existingDepartment.equals(aDepartment)) {
            existingDepartment.removeEmployee(this);
        }
        department.addEmployee(this);
        wasSet = true;
        return wasSet;
    }

    public void delete() {
        Department placeholderDepartment = department;
        this.department = null;
        if(placeholderDepartment != null) {
            placeholderDepartment.removeEmployee(this);
        }
        super.delete();
    }

    public String getFullName() {
        // Implementation needed
        return null;
    }

    public String getEmployeeInfo() {
        // Implementation needed
        return null;
    }

    public Integer calculateTenure() {
        // Implementation needed
        return null;
    }


    public String toString() {
        return super.toString() + "["+
                "employeeId" + ":" + getEmployeeId()+ "," +
                "departmentName" + ":" + getDepartmentName()+ "]" + System.getProperties().getProperty("line.separator") +
                "  " + "department = "+(getDepartment()!=null?Integer.toHexString(System.identityHashCode(getDepartment())):"null");
    }
}

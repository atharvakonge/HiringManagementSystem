package edu.neu.recruitment.model.department;

import edu.neu.recruitment.model.person.Employee;
import java.util.*;

public class Department {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Department Attributes
    private String deptId;
    private String name;

    //Department Associations
    private List<Employee> employees;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Department(String aDeptId, String aName) {
        deptId = aDeptId;
        name = aName;
        employees = new ArrayList<Employee>();
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setDeptId(String aDeptId) {
        boolean wasSet = false;
        deptId = aDeptId;
        wasSet = true;
        return wasSet;
    }

    public boolean setName(String aName) {
        boolean wasSet = false;
        name = aName;
        wasSet = true;
        return wasSet;
    }

    public String getDeptId() {
        return deptId;
    }

    public String getName() {
        return name;
    }

    /* Code from template association_GetMany */
    public Employee getEmployee(int index) {
        Employee aEmployee = employees.get(index);
        return aEmployee;
    }

    public List<Employee> getEmployees() {
        List<Employee> newEmployees = Collections.unmodifiableList(employees);
        return newEmployees;
    }

    public int numberOfEmployees() {
        int number = employees.size();
        return number;
    }

    public boolean hasEmployees() {
        boolean has = employees.size() > 0;
        return has;
    }

    public int indexOfEmployee(Employee aEmployee) {
        int index = employees.indexOf(aEmployee);
        return index;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfEmployees() {
        return 0;
    }

    /* Code from template association_AddManyToOne */
    public Employee addEmployee(String aPersonId, String aName, String aEmail, String aEmployeeId, String aDepartmentName) {
        return new Employee(aPersonId, aName, aEmail, aEmployeeId, aDepartmentName, this);
    }

    public boolean addEmployee(Employee aEmployee) {
        boolean wasAdded = false;
        if (employees.contains(aEmployee)) { return false; }
        Department existingDepartment = aEmployee.getDepartment();
        boolean isNewDepartment = existingDepartment != null && !this.equals(existingDepartment);
        if (isNewDepartment) {
            aEmployee.setDepartment(this);
        } else {
            employees.add(aEmployee);
        }
        wasAdded = true;
        return wasAdded;
    }

    public boolean removeEmployee(Employee aEmployee) {
        boolean wasRemoved = false;
        //Unable to remove aEmployee, as it must always have a department
        if (!this.equals(aEmployee.getDepartment())) {
            employees.remove(aEmployee);
            wasRemoved = true;
        }
        return wasRemoved;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addEmployeeAt(Employee aEmployee, int index) {
        boolean wasAdded = false;
        if(addEmployee(aEmployee)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfEmployees()) { index = numberOfEmployees() - 1; }
            employees.remove(aEmployee);
            employees.add(index, aEmployee);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveEmployeeAt(Employee aEmployee, int index) {
        boolean wasAdded = false;
        if(employees.contains(aEmployee)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfEmployees()) { index = numberOfEmployees() - 1; }
            employees.remove(aEmployee);
            employees.add(index, aEmployee);
            wasAdded = true;
        } else {
            wasAdded = addEmployeeAt(aEmployee, index);
        }
        return wasAdded;
    }

    public void delete() {
        for(int i=employees.size(); i > 0; i--) {
            Employee aEmployee = employees.get(i - 1);
            aEmployee.delete();
        }
    }

    public void addEmployee() {
        // Implementation needed
    }

    public String getBudgetInfo() {
        // Implementation needed
        return null;
    }


    public String toString() {
        return super.toString() + "["+
                "deptId" + ":" + getDeptId()+ "," +
                "name" + ":" + getName()+ "]";
    }
}

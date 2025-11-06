package edu.neu.recruitment.model.employee;

import edu.neu.recruitment.model.person.Employee;
import edu.neu.recruitment.model.department.Department;
import edu.neu.recruitment.model.job.JobPosting;
import edu.neu.recruitment.model.interview.Interview;
import java.util.*;

public class HRManager extends Employee {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //HRManager Associations
    private List<JobPosting> manages;
    private List<Interview> schedules;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public HRManager(String aPersonId, String aName, String aEmail, String aEmployeeId, String aDepartmentName, Department aDepartment) {
        super(aPersonId, aName, aEmail, aEmployeeId, aDepartmentName, aDepartment);
        manages = new ArrayList<JobPosting>();
        schedules = new ArrayList<Interview>();
    }

    //------------------------
    // INTERFACE
    //------------------------

    /* Code from template association_GetMany */
    public JobPosting getManage(int index) {
        JobPosting aManage = manages.get(index);
        return aManage;
    }

    public List<JobPosting> getManages() {
        List<JobPosting> newManages = Collections.unmodifiableList(manages);
        return newManages;
    }

    public int numberOfManages() {
        int number = manages.size();
        return number;
    }

    public boolean hasManages() {
        boolean has = manages.size() > 0;
        return has;
    }

    public int indexOfManage(JobPosting aManage) {
        int index = manages.indexOf(aManage);
        return index;
    }

    /* Code from template association_GetMany */
    public Interview getSchedule(int index) {
        Interview aSchedule = schedules.get(index);
        return aSchedule;
    }

    public List<Interview> getSchedules() {
        List<Interview> newSchedules = Collections.unmodifiableList(schedules);
        return newSchedules;
    }

    public int numberOfSchedules() {
        int number = schedules.size();
        return number;
    }

    public boolean hasSchedules() {
        boolean has = schedules.size() > 0;
        return has;
    }

    public int indexOfSchedule(Interview aSchedule) {
        int index = schedules.indexOf(aSchedule);
        return index;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfManages() {
        return 0;
    }

    /* Code from template association_AddUnidirectionalMany */
    public boolean addManage(JobPosting aManage) {
        boolean wasAdded = false;
        if (manages.contains(aManage)) { return false; }
        manages.add(aManage);
        wasAdded = true;
        return wasAdded;
    }

    public boolean removeManage(JobPosting aManage) {
        boolean wasRemoved = false;
        if (manages.contains(aManage)) {
            manages.remove(aManage);
            wasRemoved = true;
        }
        return wasRemoved;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addManageAt(JobPosting aManage, int index) {
        boolean wasAdded = false;
        if(addManage(aManage)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfManages()) { index = numberOfManages() - 1; }
            manages.remove(aManage);
            manages.add(index, aManage);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveManageAt(JobPosting aManage, int index) {
        boolean wasAdded = false;
        if(manages.contains(aManage)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfManages()) { index = numberOfManages() - 1; }
            manages.remove(aManage);
            manages.add(index, aManage);
            wasAdded = true;
        } else {
            wasAdded = addManageAt(aManage, index);
        }
        return wasAdded;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfSchedules() {
        return 0;
    }

    /* Code from template association_AddUnidirectionalMany */
    public boolean addSchedule(Interview aSchedule) {
        boolean wasAdded = false;
        if (schedules.contains(aSchedule)) { return false; }
        schedules.add(aSchedule);
        wasAdded = true;
        return wasAdded;
    }

    public boolean removeSchedule(Interview aSchedule) {
        boolean wasRemoved = false;
        if (schedules.contains(aSchedule)) {
            schedules.remove(aSchedule);
            wasRemoved = true;
        }
        return wasRemoved;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addScheduleAt(Interview aSchedule, int index) {
        boolean wasAdded = false;
        if(addSchedule(aSchedule)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfSchedules()) { index = numberOfSchedules() - 1; }
            schedules.remove(aSchedule);
            schedules.add(index, aSchedule);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveScheduleAt(Interview aSchedule, int index) {
        boolean wasAdded = false;
        if(schedules.contains(aSchedule)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfSchedules()) { index = numberOfSchedules() - 1; }
            schedules.remove(aSchedule);
            schedules.add(index, aSchedule);
            wasAdded = true;
        } else {
            wasAdded = addScheduleAt(aSchedule, index);
        }
        return wasAdded;
    }

    public void delete() {
        manages.clear();
        schedules.clear();
        super.delete();
    }

    public void createJobPosting() {
        // Implementation needed
    }

    public void reviewApplications() {
        // Implementation needed
    }
}
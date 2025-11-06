package edu.neu.recruitment.model.employee;

import edu.neu.recruitment.model.person.Employee;
import edu.neu.recruitment.model.department.Department;
import edu.neu.recruitment.model.offer.Evaluation;
import edu.neu.recruitment.model.interview.Interview;
import java.util.*;

public class Interviewer extends Employee {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Interviewer Associations
    private List<Evaluation> provides;
    private List<Interview> interviews;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Interviewer(String aPersonId, String aName, String aEmail, String aEmployeeId, String aDepartmentName, Department aDepartment) {
        super(aPersonId, aName, aEmail, aEmployeeId, aDepartmentName, aDepartment);
        provides = new ArrayList<Evaluation>();
        interviews = new ArrayList<Interview>();
    }

    //------------------------
    // INTERFACE
    //------------------------

    /* Code from template association_GetMany */
    public Evaluation getProvide(int index) {
        Evaluation aProvide = provides.get(index);
        return aProvide;
    }

    public List<Evaluation> getProvides() {
        List<Evaluation> newProvides = Collections.unmodifiableList(provides);
        return newProvides;
    }

    public int numberOfProvides() {
        int number = provides.size();
        return number;
    }

    public boolean hasProvides() {
        boolean has = provides.size() > 0;
        return has;
    }

    public int indexOfProvide(Evaluation aProvide) {
        int index = provides.indexOf(aProvide);
        return index;
    }

    /* Code from template association_GetMany */
    public Interview getInterview(int index) {
        Interview aInterview = interviews.get(index);
        return aInterview;
    }

    public List<Interview> getInterviews() {
        List<Interview> newInterviews = Collections.unmodifiableList(interviews);
        return newInterviews;
    }

    public int numberOfInterviews() {
        int number = interviews.size();
        return number;
    }

    public boolean hasInterviews() {
        boolean has = interviews.size() > 0;
        return has;
    }

    public int indexOfInterview(Interview aInterview) {
        int index = interviews.indexOf(aInterview);
        return index;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfProvides() {
        return 0;
    }

    /* Code from template association_AddUnidirectionalMany */
    public boolean addProvide(Evaluation aProvide) {
        boolean wasAdded = false;
        if (provides.contains(aProvide)) { return false; }
        provides.add(aProvide);
        wasAdded = true;
        return wasAdded;
    }

    public boolean removeProvide(Evaluation aProvide) {
        boolean wasRemoved = false;
        if (provides.contains(aProvide)) {
            provides.remove(aProvide);
            wasRemoved = true;
        }
        return wasRemoved;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addProvideAt(Evaluation aProvide, int index) {
        boolean wasAdded = false;
        if(addProvide(aProvide)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfProvides()) { index = numberOfProvides() - 1; }
            provides.remove(aProvide);
            provides.add(index, aProvide);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveProvideAt(Evaluation aProvide, int index) {
        boolean wasAdded = false;
        if(provides.contains(aProvide)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfProvides()) { index = numberOfProvides() - 1; }
            provides.remove(aProvide);
            provides.add(index, aProvide);
            wasAdded = true;
        } else {
            wasAdded = addProvideAt(aProvide, index);
        }
        return wasAdded;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfInterviews() {
        return 0;
    }

    /* Code from template association_AddManyToManyMethod */
    public boolean addInterview(Interview aInterview) {
        boolean wasAdded = false;
        if (interviews.contains(aInterview)) { return false; }
        interviews.add(aInterview);
        if (aInterview.indexOfConducted_by(this) != -1) {
            wasAdded = true;
        } else {
            wasAdded = aInterview.addConducted_by(this);
            if (!wasAdded) {
                interviews.remove(aInterview);
            }
        }
        return wasAdded;
    }

    /* Code from template association_RemoveMany */
    public boolean removeInterview(Interview aInterview) {
        boolean wasRemoved = false;
        if (!interviews.contains(aInterview)) {
            return wasRemoved;
        }

        int oldIndex = interviews.indexOf(aInterview);
        interviews.remove(oldIndex);
        if (aInterview.indexOfConducted_by(this) == -1) {
            wasRemoved = true;
        } else {
            wasRemoved = aInterview.removeConducted_by(this);
            if (!wasRemoved) {
                interviews.add(oldIndex,aInterview);
            }
        }
        return wasRemoved;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addInterviewAt(Interview aInterview, int index) {
        boolean wasAdded = false;
        if(addInterview(aInterview)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfInterviews()) { index = numberOfInterviews() - 1; }
            interviews.remove(aInterview);
            interviews.add(index, aInterview);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveInterviewAt(Interview aInterview, int index) {
        boolean wasAdded = false;
        if(interviews.contains(aInterview)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfInterviews()) { index = numberOfInterviews() - 1; }
            interviews.remove(aInterview);
            interviews.add(index, aInterview);
            wasAdded = true;
        } else {
            wasAdded = addInterviewAt(aInterview, index);
        }
        return wasAdded;
    }

    public void delete() {
        provides.clear();
        ArrayList<Interview> copyOfInterviews = new ArrayList<Interview>(interviews);
        interviews.clear();
        for(Interview aInterview : copyOfInterviews) {
            if (aInterview.numberOfConducted_by() <= Interview.minimumNumberOfConducted_by()) {
                aInterview.delete();
            } else {
                aInterview.removeConducted_by(this);
            }
        }
        super.delete();
    }

    public void conductInterview() {
        // Implementation needed
    }

    public void submitEvaluation() {
        // Implementation needed
    }
}

package edu.neu.recruitment.model.interview;

import edu.neu.recruitment.model.employee.Interviewer;
import java.util.*;
import java.sql.Date;

public class TechnicalInterview extends Interview {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //TechnicalInterview Attributes
    private List<String> problems;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public TechnicalInterview(String aInterviewId, Date aScheduledDate, Interviewer... allConducted_by) {
        super(aInterviewId, aScheduledDate, allConducted_by);
        problems = new ArrayList<String>();
    }

    //------------------------
    // INTERFACE
    //------------------------

    /* Code from template attribute_SetMany */
    public boolean addProblem(String aProblem) {
        boolean wasAdded = false;
        wasAdded = problems.add(aProblem);
        return wasAdded;
    }

    public boolean removeProblem(String aProblem) {
        boolean wasRemoved = false;
        wasRemoved = problems.remove(aProblem);
        return wasRemoved;
    }

    /* Code from template attribute_GetMany */
    public String getProblem(int index) {
        String aProblem = problems.get(index);
        return aProblem;
    }

    public String[] getProblems() {
        String[] newProblems = problems.toArray(new String[problems.size()]);
        return newProblems;
    }

    public int numberOfProblems() {
        int number = problems.size();
        return number;
    }

    public boolean hasProblems() {
        boolean has = problems.size() > 0;
        return has;
    }

    public int indexOfProblem(String aProblem) {
        int index = problems.indexOf(aProblem);
        return index;
    }

    public void delete() {
        super.delete();
    }

    public void conduct() {
        // Implementation needed
    }


    public String toString() {
        return super.toString() + "["+ "]";
    }
}

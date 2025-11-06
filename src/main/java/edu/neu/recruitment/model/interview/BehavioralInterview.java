package edu.neu.recruitment.model.interview;

import edu.neu.recruitment.model.employee.Interviewer;
import java.util.*;
import java.sql.Date;

public class BehavioralInterview extends Interview {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //BehavioralInterview Attributes
    private List<String> questions;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public BehavioralInterview(String aInterviewId, Date aScheduledDate, Interviewer... allConducted_by) {
        super(aInterviewId, aScheduledDate, allConducted_by);
        questions = new ArrayList<String>();
    }

    //------------------------
    // INTERFACE
    //------------------------

    /* Code from template attribute_SetMany */
    public boolean addQuestion(String aQuestion) {
        boolean wasAdded = false;
        wasAdded = questions.add(aQuestion);
        return wasAdded;
    }

    public boolean removeQuestion(String aQuestion) {
        boolean wasRemoved = false;
        wasRemoved = questions.remove(aQuestion);
        return wasRemoved;
    }

    /* Code from template attribute_GetMany */
    public String getQuestion(int index) {
        String aQuestion = questions.get(index);
        return aQuestion;
    }

    public String[] getQuestions() {
        String[] newQuestions = questions.toArray(new String[questions.size()]);
        return newQuestions;
    }

    public int numberOfQuestions() {
        int number = questions.size();
        return number;
    }

    public boolean hasQuestions() {
        boolean has = questions.size() > 0;
        return has;
    }

    public int indexOfQuestion(String aQuestion) {
        int index = questions.indexOf(aQuestion);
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

package edu.neu.recruitment.model.person;

import  edu.neu.recruitment.model.application.Application;
import  edu.neu.recruitment.model.interview.Interview;
import java.util.*;

public class Candidate extends Person {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Candidate Attributes
    private String resumeLink;
    private int experience;

    //Candidate Associations
    private List<Application> submits;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Candidate(String aPersonId, String aName, String aEmail, String aResumeLink, int aExperience) {
        super(aPersonId, aName, aEmail);
        resumeLink = aResumeLink;
        experience = aExperience;
        submits = new ArrayList<Application>();
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setResumeLink(String aResumeLink) {
        boolean wasSet = false;
        resumeLink = aResumeLink;
        wasSet = true;
        return wasSet;
    }

    public boolean setExperience(int aExperience) {
        boolean wasSet = false;
        experience = aExperience;
        wasSet = true;
        return wasSet;
    }

    public String getResumeLink() {
        return resumeLink;
    }

    public int getExperience() {
        return experience;
    }

    /* Code from template association_GetMany */
    public Application getSubmit(int index) {
        Application aSubmit = submits.get(index);
        return aSubmit;
    }

    public List<Application> getSubmits() {
        List<Application> newSubmits = Collections.unmodifiableList(submits);
        return newSubmits;
    }

    public int numberOfSubmits() {
        int number = submits.size();
        return number;
    }

    public boolean hasSubmits() {
        boolean has = submits.size() > 0;
        return has;
    }

    public int indexOfSubmit(Application aSubmit) {
        int index = submits.indexOf(aSubmit);
        return index;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfSubmits() {
        return 0;
    }

    /* Code from template association_AddManyToOne */
    public Application addSubmit(String aApplicationId, String aStatus, Interview... allIncludes) {
        return new Application(aApplicationId, aStatus, this, allIncludes);
    }

    public boolean addSubmit(Application aSubmit) {
        boolean wasAdded = false;
        if (submits.contains(aSubmit)) { return false; }
        Candidate existingCandidate = aSubmit.getCandidate();
        boolean isNewCandidate = existingCandidate != null && !this.equals(existingCandidate);
        if (isNewCandidate) {
            aSubmit.setCandidate(this);
        } else {
            submits.add(aSubmit);
        }
        wasAdded = true;
        return wasAdded;
    }

    public boolean removeSubmit(Application aSubmit) {
        boolean wasRemoved = false;
        //Unable to remove aSubmit, as it must always have a candidate
        if (!this.equals(aSubmit.getCandidate())) {
            submits.remove(aSubmit);
            wasRemoved = true;
        }
        return wasRemoved;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addSubmitAt(Application aSubmit, int index) {
        boolean wasAdded = false;
        if(addSubmit(aSubmit)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfSubmits()) { index = numberOfSubmits() - 1; }
            submits.remove(aSubmit);
            submits.add(index, aSubmit);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveSubmitAt(Application aSubmit, int index) {
        boolean wasAdded = false;
        if(submits.contains(aSubmit)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfSubmits()) { index = numberOfSubmits() - 1; }
            submits.remove(aSubmit);
            submits.add(index, aSubmit);
            wasAdded = true;
        } else {
            wasAdded = addSubmitAt(aSubmit, index);
        }
        return wasAdded;
    }

    public void delete() {
        for(int i=submits.size(); i > 0; i--) {
            Application aSubmit = submits.get(i - 1);
            aSubmit.delete();
        }
        super.delete();
    }

    public String getFullName() {
        // Implementation needed
        return null;
    }

    public void applyForJob() {
        // Implementation needed
    }

    public void updateProfile() {
        // Implementation needed
    }


    public String toString() {
        return super.toString() + "["+
                "resumeLink" + ":" + getResumeLink()+ "," +
                "experience" + ":" + getExperience()+ "]";
    }
}

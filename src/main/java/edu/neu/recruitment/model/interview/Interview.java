package edu.neu.recruitment.model.interview;

import edu.neu.recruitment.model.employee.Interviewer;
import java.sql.Date;
import java.util.*;

public abstract class Interview {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Interview Attributes
    private String interviewId;
    private Date scheduledDate;

    //Interview Associations
    private List<Interviewer> conducted_by;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Interview(String aInterviewId, Date aScheduledDate, Interviewer... allConducted_by) {
        interviewId = aInterviewId;
        scheduledDate = aScheduledDate;
        conducted_by = new ArrayList<Interviewer>();
        boolean didAddConducted_by = setConducted_by(allConducted_by);
        if (!didAddConducted_by) {
            throw new RuntimeException("Unable to create Interview, must have 2 to 3 conducted_by. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
        }
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setInterviewId(String aInterviewId) {
        boolean wasSet = false;
        interviewId = aInterviewId;
        wasSet = true;
        return wasSet;
    }

    public boolean setScheduledDate(Date aScheduledDate) {
        boolean wasSet = false;
        scheduledDate = aScheduledDate;
        wasSet = true;
        return wasSet;
    }

    public String getInterviewId() {
        return interviewId;
    }

    public Date getScheduledDate() {
        return scheduledDate;
    }

    /* Code from template association_GetMany */
    public Interviewer getConducted_by(int index) {
        Interviewer aConducted_by = conducted_by.get(index);
        return aConducted_by;
    }

    public List<Interviewer> getConducted_by() {
        List<Interviewer> newConducted_by = Collections.unmodifiableList(conducted_by);
        return newConducted_by;
    }

    public int numberOfConducted_by() {
        int number = conducted_by.size();
        return number;
    }

    public boolean hasConducted_by() {
        boolean has = conducted_by.size() > 0;
        return has;
    }

    public int indexOfConducted_by(Interviewer aConducted_by) {
        int index = conducted_by.indexOf(aConducted_by);
        return index;
    }

    /* Code from template association_IsNumberOfValidMethod */
    public boolean isNumberOfConducted_byValid() {
        boolean isValid = numberOfConducted_by() >= minimumNumberOfConducted_by() && numberOfConducted_by() <= maximumNumberOfConducted_by();
        return isValid;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfConducted_by() {
        return 2;
    }

    /* Code from template association_MaximumNumberOfMethod */
    public static int maximumNumberOfConducted_by() {
        return 3;
    }

    /* Code from template association_AddManyToManyMethod */
    public boolean addConducted_by(Interviewer aConducted_by) {
        boolean wasAdded = false;
        if (conducted_by.contains(aConducted_by)) { return false; }
        if (numberOfConducted_by() >= maximumNumberOfConducted_by()) {
            return wasAdded;
        }

        conducted_by.add(aConducted_by);
        if (aConducted_by.indexOfInterview(this) != -1) {
            wasAdded = true;
        } else {
            wasAdded = aConducted_by.addInterview(this);
            if (!wasAdded) {
                conducted_by.remove(aConducted_by);
            }
        }
        return wasAdded;
    }

    /* Code from template association_AddMNToMany */
    public boolean removeConducted_by(Interviewer aConducted_by) {
        boolean wasRemoved = false;
        if (!conducted_by.contains(aConducted_by)) {
            return wasRemoved;
        }

        if (numberOfConducted_by() <= minimumNumberOfConducted_by()) {
            return wasRemoved;
        }

        int oldIndex = conducted_by.indexOf(aConducted_by);
        conducted_by.remove(oldIndex);
        if (aConducted_by.indexOfInterview(this) == -1) {
            wasRemoved = true;
        } else {
            wasRemoved = aConducted_by.removeInterview(this);
            if (!wasRemoved) {
                conducted_by.add(oldIndex,aConducted_by);
            }
        }
        return wasRemoved;
    }

    /* Code from template association_SetMNToMany */
    public boolean setConducted_by(Interviewer... newConducted_by) {
        boolean wasSet = false;
        ArrayList<Interviewer> verifiedConducted_by = new ArrayList<Interviewer>();
        for (Interviewer aConducted_by : newConducted_by) {
            if (verifiedConducted_by.contains(aConducted_by)) {
                continue;
            }
            verifiedConducted_by.add(aConducted_by);
        }

        if (verifiedConducted_by.size() != newConducted_by.length || verifiedConducted_by.size() < minimumNumberOfConducted_by() || verifiedConducted_by.size() > maximumNumberOfConducted_by()) {
            return wasSet;
        }

        ArrayList<Interviewer> oldConducted_by = new ArrayList<Interviewer>(conducted_by);
        conducted_by.clear();
        for (Interviewer aNewConducted_by : verifiedConducted_by) {
            conducted_by.add(aNewConducted_by);
            if (oldConducted_by.contains(aNewConducted_by)) {
                oldConducted_by.remove(aNewConducted_by);
            } else {
                aNewConducted_by.addInterview(this);
            }
        }

        for (Interviewer anOldConducted_by : oldConducted_by) {
            anOldConducted_by.removeInterview(this);
        }
        wasSet = true;
        return wasSet;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addConducted_byAt(Interviewer aConducted_by, int index) {
        boolean wasAdded = false;
        if(addConducted_by(aConducted_by)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfConducted_by()) { index = numberOfConducted_by() - 1; }
            conducted_by.remove(aConducted_by);
            conducted_by.add(index, aConducted_by);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveConducted_byAt(Interviewer aConducted_by, int index) {
        boolean wasAdded = false;
        if(conducted_by.contains(aConducted_by)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfConducted_by()) { index = numberOfConducted_by() - 1; }
            conducted_by.remove(aConducted_by);
            conducted_by.add(index, aConducted_by);
            wasAdded = true;
        } else {
            wasAdded = addConducted_byAt(aConducted_by, index);
        }
        return wasAdded;
    }

    public void delete() {
        ArrayList<Interviewer> copyOfConducted_by = new ArrayList<Interviewer>(conducted_by);
        conducted_by.clear();
        for(Interviewer aConducted_by : copyOfConducted_by) {
            aConducted_by.removeInterview(this);
        }
    }

    public abstract void conduct();


    public String toString() {
        return super.toString() + "["+
                "interviewId" + ":" + getInterviewId()+ "]" + System.getProperties().getProperty("line.separator") +
                "  " + "scheduledDate" + "=" + (getScheduledDate() != null ? !getScheduledDate().equals(this)  ? getScheduledDate().toString().replaceAll("  ","    ") : "this" : "null");
    }
}
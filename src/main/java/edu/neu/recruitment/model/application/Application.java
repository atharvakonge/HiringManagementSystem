package edu.neu.recruitment.model.application;

import edu.neu.recruitment.model.interview.Interview;
import edu.neu.recruitment.model.person.Candidate;
import java.util.*;

public class Application {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Application Attributes
    private String applicationId;
    private String status;

    //Application Associations
    private List<Interview> includes;
    private Candidate candidate;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Application(String aApplicationId, String aStatus, Candidate aCandidate, Interview... allIncludes) {
        applicationId = aApplicationId;
        status = aStatus;
        includes = new ArrayList<Interview>();
        boolean didAddIncludes = setIncludes(allIncludes);
        if (!didAddIncludes) {
            throw new RuntimeException("Unable to create Application, must have 1 to 5 includes. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
        }
        boolean didAddCandidate = setCandidate(aCandidate);
        if (!didAddCandidate) {
            throw new RuntimeException("Unable to create submit due to candidate. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
        }
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setApplicationId(String aApplicationId) {
        boolean wasSet = false;
        applicationId = aApplicationId;
        wasSet = true;
        return wasSet;
    }

    public boolean setStatus(String aStatus) {
        boolean wasSet = false;
        status = aStatus;
        wasSet = true;
        return wasSet;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getStatus() {
        return status;
    }

    /* Code from template association_GetMany */
    public Interview getInclude(int index) {
        Interview aInclude = includes.get(index);
        return aInclude;
    }

    public List<Interview> getIncludes() {
        List<Interview> newIncludes = Collections.unmodifiableList(includes);
        return newIncludes;
    }

    public int numberOfIncludes() {
        int number = includes.size();
        return number;
    }

    public boolean hasIncludes() {
        boolean has = includes.size() > 0;
        return has;
    }

    public int indexOfInclude(Interview aInclude) {
        int index = includes.indexOf(aInclude);
        return index;
    }

    /* Code from template association_GetOne */
    public Candidate getCandidate() {
        return candidate;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfIncludes() {
        return 1;
    }

    /* Code from template association_MaximumNumberOfMethod */
    public static int maximumNumberOfIncludes() {
        return 5;
    }

    /* Code from template association_AddUnidirectionalMN */
    public boolean addInclude(Interview aInclude) {
        boolean wasAdded = false;
        if (includes.contains(aInclude)) { return false; }
        if (numberOfIncludes() < maximumNumberOfIncludes()) {
            includes.add(aInclude);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean removeInclude(Interview aInclude) {
        boolean wasRemoved = false;
        if (!includes.contains(aInclude)) {
            return wasRemoved;
        }

        if (numberOfIncludes() <= minimumNumberOfIncludes()) {
            return wasRemoved;
        }

        includes.remove(aInclude);
        wasRemoved = true;
        return wasRemoved;
    }

    /* Code from template association_SetUnidirectionalMN */
    public boolean setIncludes(Interview... newIncludes) {
        boolean wasSet = false;
        ArrayList<Interview> verifiedIncludes = new ArrayList<Interview>();
        for (Interview aInclude : newIncludes) {
            if (verifiedIncludes.contains(aInclude)) {
                continue;
            }
            verifiedIncludes.add(aInclude);
        }

        if (verifiedIncludes.size() != newIncludes.length || verifiedIncludes.size() < minimumNumberOfIncludes() || verifiedIncludes.size() > maximumNumberOfIncludes()) {
            return wasSet;
        }

        includes.clear();
        includes.addAll(verifiedIncludes);
        wasSet = true;
        return wasSet;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addIncludeAt(Interview aInclude, int index) {
        boolean wasAdded = false;
        if(addInclude(aInclude)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfIncludes()) { index = numberOfIncludes() - 1; }
            includes.remove(aInclude);
            includes.add(index, aInclude);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveIncludeAt(Interview aInclude, int index) {
        boolean wasAdded = false;
        if(includes.contains(aInclude)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfIncludes()) { index = numberOfIncludes() - 1; }
            includes.remove(aInclude);
            includes.add(index, aInclude);
            wasAdded = true;
        } else {
            wasAdded = addIncludeAt(aInclude, index);
        }
        return wasAdded;
    }

    /* Code from template association_SetOneToMany */
    public boolean setCandidate(Candidate aCandidate) {
        boolean wasSet = false;
        if (aCandidate == null) {
            return wasSet;
        }

        Candidate existingCandidate = candidate;
        candidate = aCandidate;
        if (existingCandidate != null && !existingCandidate.equals(aCandidate)) {
            existingCandidate.removeSubmit(this);
        }
        candidate.addSubmit(this);
        wasSet = true;
        return wasSet;
    }

    public void delete() {
        includes.clear();
        Candidate placeholderCandidate = candidate;
        this.candidate = null;
        if(placeholderCandidate != null) {
            placeholderCandidate.removeSubmit(this);
        }
    }

    public void updateStatus() {
        // Implementation needed
    }


    public String toString() {
        return super.toString() + "["+
                "applicationId" + ":" + getApplicationId()+ "," +
                "status" + ":" + getStatus()+ "]" + System.getProperties().getProperty("line.separator") +
                "  " + "candidate = "+(getCandidate()!=null?Integer.toHexString(System.identityHashCode(getCandidate())):"null");
    }
}

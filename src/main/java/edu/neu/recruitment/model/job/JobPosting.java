package edu.neu.recruitment.model.job;

import edu.neu.recruitment.model.application.Application;
import java.util.*;

public class JobPosting {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //JobPosting Attributes
    private String jobId;
    private String title;
    private String status;

    //JobPosting Associations
    private List<Benefits> benefits;
    private List<Requirements> requirements;
    private List<Application> receives;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public JobPosting(String aJobId, String aTitle, String aStatus) {
        jobId = aJobId;
        title = aTitle;
        status = aStatus;
        benefits = new ArrayList<Benefits>();
        requirements = new ArrayList<Requirements>();
        receives = new ArrayList<Application>();
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setJobId(String aJobId) {
        boolean wasSet = false;
        jobId = aJobId;
        wasSet = true;
        return wasSet;
    }

    public boolean setTitle(String aTitle) {
        boolean wasSet = false;
        title = aTitle;
        wasSet = true;
        return wasSet;
    }

    public boolean setStatus(String aStatus) {
        boolean wasSet = false;
        status = aStatus;
        wasSet = true;
        return wasSet;
    }

    public String getJobId() {
        return jobId;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    /* Code from template association_GetMany */
    public Benefits getBenefit(int index) {
        Benefits aBenefit = benefits.get(index);
        return aBenefit;
    }

    public List<Benefits> getBenefits() {
        List<Benefits> newBenefits = Collections.unmodifiableList(benefits);
        return newBenefits;
    }

    public int numberOfBenefits() {
        int number = benefits.size();
        return number;
    }

    public boolean hasBenefits() {
        boolean has = benefits.size() > 0;
        return has;
    }

    public int indexOfBenefit(Benefits aBenefit) {
        int index = benefits.indexOf(aBenefit);
        return index;
    }

    /* Code from template association_GetMany */
    public Requirements getRequirement(int index) {
        Requirements aRequirement = requirements.get(index);
        return aRequirement;
    }

    public List<Requirements> getRequirements() {
        List<Requirements> newRequirements = Collections.unmodifiableList(requirements);
        return newRequirements;
    }

    public int numberOfRequirements() {
        int number = requirements.size();
        return number;
    }

    public boolean hasRequirements() {
        boolean has = requirements.size() > 0;
        return has;
    }

    public int indexOfRequirement(Requirements aRequirement) {
        int index = requirements.indexOf(aRequirement);
        return index;
    }

    /* Code from template association_GetMany */
    public Application getReceive(int index) {
        Application aReceive = receives.get(index);
        return aReceive;
    }

    public List<Application> getReceives() {
        List<Application> newReceives = Collections.unmodifiableList(receives);
        return newReceives;
    }

    public int numberOfReceives() {
        int number = receives.size();
        return number;
    }

    public boolean hasReceives() {
        boolean has = receives.size() > 0;
        return has;
    }

    public int indexOfReceive(Application aReceive) {
        int index = receives.indexOf(aReceive);
        return index;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfBenefits() {
        return 0;
    }

    /* Code from template association_AddManyToOne */
    public Benefits addBenefit(String aHealthInsurance) {
        return new Benefits(aHealthInsurance, this);
    }

    public boolean addBenefit(Benefits aBenefit) {
        boolean wasAdded = false;
        if (benefits.contains(aBenefit)) { return false; }
        JobPosting existingJobPosting = aBenefit.getJobPosting();
        boolean isNewJobPosting = existingJobPosting != null && !this.equals(existingJobPosting);
        if (isNewJobPosting) {
            aBenefit.setJobPosting(this);
        } else {
            benefits.add(aBenefit);
        }
        wasAdded = true;
        return wasAdded;
    }

    public boolean removeBenefit(Benefits aBenefit) {
        boolean wasRemoved = false;
        //Unable to remove aBenefit, as it must always have a jobPosting
        if (!this.equals(aBenefit.getJobPosting())) {
            benefits.remove(aBenefit);
            wasRemoved = true;
        }
        return wasRemoved;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addBenefitAt(Benefits aBenefit, int index) {
        boolean wasAdded = false;
        if(addBenefit(aBenefit)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfBenefits()) { index = numberOfBenefits() - 1; }
            benefits.remove(aBenefit);
            benefits.add(index, aBenefit);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveBenefitAt(Benefits aBenefit, int index) {
        boolean wasAdded = false;
        if(benefits.contains(aBenefit)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfBenefits()) { index = numberOfBenefits() - 1; }
            benefits.remove(aBenefit);
            benefits.add(index, aBenefit);
            wasAdded = true;
        } else {
            wasAdded = addBenefitAt(aBenefit, index);
        }
        return wasAdded;
    }

    /* Code from template association_IsNumberOfValidMethod */
    public boolean isNumberOfRequirementsValid() {
        boolean isValid = numberOfRequirements() >= minimumNumberOfRequirements();
        return isValid;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfRequirements() {
        return 1;
    }

    /* Code from template association_AddMandatoryManyToOne */
    public Requirements addRequirement(String aEducation, int aExperience) {
        Requirements aNewRequirement = new Requirements(aEducation, aExperience, this);
        return aNewRequirement;
    }

    public boolean addRequirement(Requirements aRequirement) {
        boolean wasAdded = false;
        if (requirements.contains(aRequirement)) { return false; }
        JobPosting existingJobPosting = aRequirement.getJobPosting();
        boolean isNewJobPosting = existingJobPosting != null && !this.equals(existingJobPosting);

        if (isNewJobPosting && existingJobPosting.numberOfRequirements() <= minimumNumberOfRequirements()) {
            return wasAdded;
        }
        if (isNewJobPosting) {
            aRequirement.setJobPosting(this);
        } else {
            requirements.add(aRequirement);
        }
        wasAdded = true;
        return wasAdded;
    }

    public boolean removeRequirement(Requirements aRequirement) {
        boolean wasRemoved = false;
        //Unable to remove aRequirement, as it must always have a jobPosting
        if (this.equals(aRequirement.getJobPosting())) {
            return wasRemoved;
        }

        //jobPosting already at minimum (1)
        if (numberOfRequirements() <= minimumNumberOfRequirements()) {
            return wasRemoved;
        }

        requirements.remove(aRequirement);
        wasRemoved = true;
        return wasRemoved;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addRequirementAt(Requirements aRequirement, int index) {
        boolean wasAdded = false;
        if(addRequirement(aRequirement)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfRequirements()) { index = numberOfRequirements() - 1; }
            requirements.remove(aRequirement);
            requirements.add(index, aRequirement);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveRequirementAt(Requirements aRequirement, int index) {
        boolean wasAdded = false;
        if(requirements.contains(aRequirement)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfRequirements()) { index = numberOfRequirements() - 1; }
            requirements.remove(aRequirement);
            requirements.add(index, aRequirement);
            wasAdded = true;
        } else {
            wasAdded = addRequirementAt(aRequirement, index);
        }
        return wasAdded;
    }

    /* Code from template association_MinimumNumberOfMethod */
    public static int minimumNumberOfReceives() {
        return 0;
    }

    /* Code from template association_AddUnidirectionalMany */
    public boolean addReceive(Application aReceive) {
        boolean wasAdded = false;
        if (receives.contains(aReceive)) { return false; }
        receives.add(aReceive);
        wasAdded = true;
        return wasAdded;
    }

    public boolean removeReceive(Application aReceive) {
        boolean wasRemoved = false;
        if (receives.contains(aReceive)) {
            receives.remove(aReceive);
            wasRemoved = true;
        }
        return wasRemoved;
    }

    /* Code from template association_AddIndexControlFunctions */
    public boolean addReceiveAt(Application aReceive, int index) {
        boolean wasAdded = false;
        if(addReceive(aReceive)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfReceives()) { index = numberOfReceives() - 1; }
            receives.remove(aReceive);
            receives.add(index, aReceive);
            wasAdded = true;
        }
        return wasAdded;
    }

    public boolean addOrMoveReceiveAt(Application aReceive, int index) {
        boolean wasAdded = false;
        if(receives.contains(aReceive)) {
            if(index < 0 ) { index = 0; }
            if(index > numberOfReceives()) { index = numberOfReceives() - 1; }
            receives.remove(aReceive);
            receives.add(index, aReceive);
            wasAdded = true;
        } else {
            wasAdded = addReceiveAt(aReceive, index);
        }
        return wasAdded;
    }

    public void delete() {
        while (benefits.size() > 0) {
            Benefits aBenefit = benefits.get(benefits.size() - 1);
            aBenefit.delete();
            benefits.remove(aBenefit);
        }

        while (requirements.size() > 0) {
            Requirements aRequirement = requirements.get(requirements.size() - 1);
            aRequirement.delete();
            requirements.remove(aRequirement);
        }

        receives.clear();
    }

    public void publish() {
        // Implementation needed
    }

    public boolean isActive() {
        // Implementation needed
        return false;
    }


    public String toString() {
        return super.toString() + "["+
                "jobId" + ":" + getJobId()+ "," +
                "title" + ":" + getTitle()+ "," +
                "status" + ":" + getStatus()+ "]";
    }
}

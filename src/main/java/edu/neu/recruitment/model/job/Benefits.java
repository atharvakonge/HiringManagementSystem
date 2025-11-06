package edu.neu.recruitment.model.job;

public class Benefits {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Benefits Attributes
    private String healthInsurance;

    //Benefits Associations
    private JobPosting jobPosting;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Benefits(String aHealthInsurance, JobPosting aJobPosting) {
        healthInsurance = aHealthInsurance;
        boolean didAddJobPosting = setJobPosting(aJobPosting);
        if (!didAddJobPosting) {
            throw new RuntimeException("Unable to create benefit due to jobPosting. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
        }
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setHealthInsurance(String aHealthInsurance) {
        boolean wasSet = false;
        healthInsurance = aHealthInsurance;
        wasSet = true;
        return wasSet;
    }

    public String getHealthInsurance() {
        return healthInsurance;
    }

    /* Code from template association_GetOne */
    public JobPosting getJobPosting() {
        return jobPosting;
    }

    /* Code from template association_SetOneToMany */
    public boolean setJobPosting(JobPosting aJobPosting) {
        boolean wasSet = false;
        if (aJobPosting == null) {
            return wasSet;
        }

        JobPosting existingJobPosting = jobPosting;
        jobPosting = aJobPosting;
        if (existingJobPosting != null && !existingJobPosting.equals(aJobPosting)) {
            existingJobPosting.removeBenefit(this);
        }
        jobPosting.addBenefit(this);
        wasSet = true;
        return wasSet;
    }

    public void delete() {
        JobPosting placeholderJobPosting = jobPosting;
        this.jobPosting = null;
        if(placeholderJobPosting != null) {
            placeholderJobPosting.removeBenefit(this);
        }
    }

    public double calculateBonus() {
        // Implementation needed
        return 0.0;
    }


    public String toString() {
        return super.toString() + "["+
                "healthInsurance" + ":" + getHealthInsurance()+ "]" + System.getProperties().getProperty("line.separator") +
                "  " + "jobPosting = "+(getJobPosting()!=null?Integer.toHexString(System.identityHashCode(getJobPosting())):"null");
    }
}

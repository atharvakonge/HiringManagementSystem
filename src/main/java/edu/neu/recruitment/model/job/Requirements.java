package edu.neu.recruitment.model.job;

public class Requirements {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Requirements Attributes
    private String education;
    private int experience;

    //Requirements Associations
    private JobPosting jobPosting;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Requirements(String aEducation, int aExperience, JobPosting aJobPosting) {
        education = aEducation;
        experience = aExperience;
        boolean didAddJobPosting = setJobPosting(aJobPosting);
        if (!didAddJobPosting) {
            throw new RuntimeException("Unable to create requirement due to jobPosting. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
        }
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setEducation(String aEducation) {
        boolean wasSet = false;
        education = aEducation;
        wasSet = true;
        return wasSet;
    }

    public boolean setExperience(int aExperience) {
        boolean wasSet = false;
        experience = aExperience;
        wasSet = true;
        return wasSet;
    }

    public String getEducation() {
        return education;
    }

    public int getExperience() {
        return experience;
    }

    /* Code from template association_GetOne */
    public JobPosting getJobPosting() {
        return jobPosting;
    }

    /* Code from template association_SetOneToMandatoryMany */
    public boolean setJobPosting(JobPosting aJobPosting) {
        boolean wasSet = false;
        //Must provide jobPosting to requirement
        if (aJobPosting == null) {
            return wasSet;
        }

        if (jobPosting != null && jobPosting.numberOfRequirements() <= JobPosting.minimumNumberOfRequirements()) {
            return wasSet;
        }

        JobPosting existingJobPosting = jobPosting;
        jobPosting = aJobPosting;
        if (existingJobPosting != null && !existingJobPosting.equals(aJobPosting)) {
            boolean didRemove = existingJobPosting.removeRequirement(this);
            if (!didRemove) {
                jobPosting = existingJobPosting;
                return wasSet;
            }
        }
        jobPosting.addRequirement(this);
        wasSet = true;
        return wasSet;
    }

    public void delete() {
        JobPosting placeholderJobPosting = jobPosting;
        this.jobPosting = null;
        if(placeholderJobPosting != null) {
            placeholderJobPosting.removeRequirement(this);
        }
    }

    public boolean validateCandidate() {
        // Implementation needed
        return false;
    }


    public String toString() {
        return super.toString() + "["+
                "education" + ":" + getEducation()+ "," +
                "experience" + ":" + getExperience()+ "]" + System.getProperties().getProperty("line.separator") +
                "  " + "jobPosting = "+(getJobPosting()!=null?Integer.toHexString(System.identityHashCode(getJobPosting())):"null");
    }
}

package edu.neu.recruitment.model.interview;

import edu.neu.recruitment.model.employee.Interviewer;
import java.sql.Date;

public class PhoneScreening extends Interview {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //PhoneScreening Attributes
    private String phoneNumber;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public PhoneScreening(String aInterviewId, Date aScheduledDate, String aPhoneNumber, Interviewer... allConducted_by) {
        super(aInterviewId, aScheduledDate, allConducted_by);
        phoneNumber = aPhoneNumber;
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setPhoneNumber(String aPhoneNumber) {
        boolean wasSet = false;
        phoneNumber = aPhoneNumber;
        wasSet = true;
        return wasSet;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void delete() {
        super.delete();
    }

    public void conduct() {
        // Implementation needed
    }


    public String toString() {
        return super.toString() + "["+
                "phoneNumber" + ":" + getPhoneNumber()+ "]";
    }
}

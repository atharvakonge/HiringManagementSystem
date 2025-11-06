package edu.neu.recruitment.model.offer;

import java.sql.Date;

public class Offer {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Offer Attributes
    private String offerId;
    private Date offerDate;

    //Offer Associations
    private Salary salary;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Offer(String aOfferId, Date aOfferDate, Salary aSalary) {
        offerId = aOfferId;
        offerDate = aOfferDate;
        if (aSalary == null || aSalary.getOffer() != null) {
            throw new RuntimeException("Unable to create Offer due to aSalary. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
        }
        salary = aSalary;
    }

    public Offer(String aOfferId, Date aOfferDate, double aBaseSalaryForSalary, double aBonusForSalary) {
        offerId = aOfferId;
        offerDate = aOfferDate;
        salary = new Salary(aBaseSalaryForSalary, aBonusForSalary, this);
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setOfferId(String aOfferId) {
        boolean wasSet = false;
        offerId = aOfferId;
        wasSet = true;
        return wasSet;
    }

    public boolean setOfferDate(Date aOfferDate) {
        boolean wasSet = false;
        offerDate = aOfferDate;
        wasSet = true;
        return wasSet;
    }

    public String getOfferId() {
        return offerId;
    }

    public Date getOfferDate() {
        return offerDate;
    }

    /* Code from template association_GetOne */
    public Salary getSalary() {
        return salary;
    }

    public void delete() {
        Salary existingSalary = salary;
        salary = null;
        if (existingSalary != null) {
            existingSalary.delete();
        }
    }

    public void extend() {
        // Implementation needed
    }


    public String toString() {
        return super.toString() + "["+
                "offerId" + ":" + getOfferId()+ "]" + System.getProperties().getProperty("line.separator") +
                "  " + "offerDate" + "=" + (getOfferDate() != null ? !getOfferDate().equals(this)  ? getOfferDate().toString().replaceAll("  ","    ") : "this" : "null") + System.getProperties().getProperty("line.separator") +
                "  " + "salary = "+(getSalary()!=null?Integer.toHexString(System.identityHashCode(getSalary())):"null");
    }
}

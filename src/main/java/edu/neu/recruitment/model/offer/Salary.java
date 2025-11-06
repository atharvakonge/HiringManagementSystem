package edu.neu.recruitment.model.offer;

import java.sql.Date;

public class Salary {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Salary Attributes
    private double baseSalary;
    private double bonus;

    //Salary Associations
    private Offer offer;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Salary(double aBaseSalary, double aBonus, Offer aOffer) {
        baseSalary = aBaseSalary;
        bonus = aBonus;
        if (aOffer == null || aOffer.getSalary() != null) {
            throw new RuntimeException("Unable to create Salary due to aOffer. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
        }
        offer = aOffer;
    }

    public Salary(double aBaseSalary, double aBonus, String aOfferIdForOffer, Date aOfferDateForOffer) {
        baseSalary = aBaseSalary;
        bonus = aBonus;
        offer = new Offer(aOfferIdForOffer, aOfferDateForOffer, this);
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setBaseSalary(double aBaseSalary) {
        boolean wasSet = false;
        baseSalary = aBaseSalary;
        wasSet = true;
        return wasSet;
    }

    public boolean setBonus(double aBonus) {
        boolean wasSet = false;
        bonus = aBonus;
        wasSet = true;
        return wasSet;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double getBonus() {
        return bonus;
    }

    /* Code from template association_GetOne */
    public Offer getOffer() {
        return offer;
    }

    public void delete() {
        Offer existingOffer = offer;
        offer = null;
        if (existingOffer != null) {
            existingOffer.delete();
        }
    }

    public double getTotalComp() {
        // Implementation needed
        return 0.0;
    }


    public String toString() {
        return super.toString() + "["+
                "baseSalary" + ":" + getBaseSalary()+ "," +
                "bonus" + ":" + getBonus()+ "]" + System.getProperties().getProperty("line.separator") +
                "  " + "offer = "+(getOffer()!=null?Integer.toHexString(System.identityHashCode(getOffer())):"null");
    }
}

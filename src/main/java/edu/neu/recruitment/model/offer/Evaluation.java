package edu.neu.recruitment.model.offer;

public class Evaluation {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Evaluation Attributes
    private int score;
    private String comments;

    //Evaluation Associations
    private Offer offer;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Evaluation(int aScore, String aComments, Offer aOffer) {
        score = aScore;
        comments = aComments;
        if (!setOffer(aOffer)) {
            throw new RuntimeException("Unable to create Evaluation due to aOffer. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
        }
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setScore(int aScore) {
        boolean wasSet = false;
        score = aScore;
        wasSet = true;
        return wasSet;
    }

    public boolean setComments(String aComments) {
        boolean wasSet = false;
        comments = aComments;
        wasSet = true;
        return wasSet;
    }

    public int getScore() {
        return score;
    }

    public String getComments() {
        return comments;
    }

    /* Code from template association_GetOne */
    public Offer getOffer() {
        return offer;
    }

    /* Code from template association_SetUnidirectionalOne */
    public boolean setOffer(Offer aNewOffer) {
        boolean wasSet = false;
        if (aNewOffer != null) {
            offer = aNewOffer;
            wasSet = true;
        }
        return wasSet;
    }

    public void delete() {
        offer = null;
    }

    public int calculateScore() {
        // Implementation needed
        return 0;
    }


    public String toString() {
        return super.toString() + "["+
                "score" + ":" + getScore()+ "," +
                "comments" + ":" + getComments()+ "]" + System.getProperties().getProperty("line.separator") +
                "  " + "offer = "+(getOffer()!=null?Integer.toHexString(System.identityHashCode(getOffer())):"null");
    }
}

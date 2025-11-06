package edu.neu.recruitment.model.person;

public abstract class Person {

    //------------------------
    // MEMBER VARIABLES
    //------------------------

    //Person Attributes
    private String personId;
    private String name;
    private String email;

    //------------------------
    // CONSTRUCTOR
    //------------------------

    public Person(String aPersonId, String aName, String aEmail) {
        personId = aPersonId;
        name = aName;
        email = aEmail;
    }

    //------------------------
    // INTERFACE
    //------------------------

    public boolean setPersonId(String aPersonId) {
        boolean wasSet = false;
        personId = aPersonId;
        wasSet = true;
        return wasSet;
    }

    public boolean setName(String aName) {
        boolean wasSet = false;
        name = aName;
        wasSet = true;
        return wasSet;
    }

    public boolean setEmail(String aEmail) {
        boolean wasSet = false;
        email = aEmail;
        wasSet = true;
        return wasSet;
    }

    public String getPersonId() {
        return personId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void delete() {}

    public abstract String getFullName();


    public String toString() {
        return super.toString() + "["+
                "personId" + ":" + getPersonId()+ "," +
                "name" + ":" + getName()+ "," +
                "email" + ":" + getEmail()+ "]";
    }
}

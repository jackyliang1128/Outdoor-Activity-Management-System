package ca.ubc.cs304.model;

public class Photographer {
    private int photographerID;
    private String name;
    private String experience;

    public Photographer(int photographerID, String name, String experience) {
        this.photographerID = photographerID;
        this.name = name;
        this.experience = experience;
    }

    public int getPhotographerID() {
        return photographerID;
    }

    public String getName() {
        return name;
    }

    public String getExperience() {
        return experience;
    }
}

package ca.ubc.cs304.model;

public class Photographer {

    private int photographerID;
    private String name;
    private String experience;
    private int trailHiked;
    private float distanceHiked;
    private String phoneNumber;

    public Photographer(int photographerID, String name, String experience, int trailHiked, float distanceHiked, String phoneNumber) {
        this.photographerID = photographerID;
        this.name = name;
        this.experience = experience;
        this.trailHiked = trailHiked;
        this.distanceHiked = distanceHiked;
        this.phoneNumber = phoneNumber;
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

    public int getTrailHiked() {
        return trailHiked;
    }

    public float getDistanceHiked() {
        return distanceHiked;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }


}

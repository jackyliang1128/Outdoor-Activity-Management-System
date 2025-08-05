package ca.ubc.cs304.model;

public class Camper {
    private int camperID;
    private String name;
    private String tentType;
    private int trailHiked;
    private float distanceHiked;
    private String phoneNumber;

    public Camper(int camperID, String name, String tentType, int trailHiked, float distanceHiked, String phoneNumber) {
        this.camperID = camperID;
        this.name = name;
        this.tentType = tentType;
        this.trailHiked = trailHiked;
        this.distanceHiked = distanceHiked;
        this.phoneNumber = phoneNumber;
    }

    public int getCamperID() {
        return camperID;
    }

    public String getName() {
        return name;
    }

    public String getTentType() {
        return tentType;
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

package ca.ubc.cs304.model;

public class Camper {
    private int camperID;
    private String name;
    private String tentType;

    public Camper(int camperID, String name, String tentType) {
        this.camperID = camperID;
        this.name = name;
        this.tentType = tentType;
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
}

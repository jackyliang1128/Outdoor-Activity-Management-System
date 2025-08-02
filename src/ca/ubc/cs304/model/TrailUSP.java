package ca.ubc.cs304.model;

public class TrailUSP {
    private int trailID;
    private String tagName;
    private String description;

    public TrailUSP(String description, String tagName, int trailID) {
        this.description = description;
        this.tagName = tagName;
        this.trailID = trailID;
    }

    public int getTrailID() {
        return trailID;
    }

    public String getTagName() {
        return tagName;
    }

    public String getDescription() {
        return description;
    }
}

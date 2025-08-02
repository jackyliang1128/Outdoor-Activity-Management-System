package ca.ubc.cs304.model;

public class Trail {
    private int trailID;
    private String name;
    private int length;
    private int elevation;
    private int difficulty;

    public Trail(int trailID, String name, int length, int elevation, int difficulty) {
        this.trailID = trailID;
        this.name = name;
        this.length = length;
        this.elevation = elevation;
        this.difficulty = difficulty;
    }

    public int getTrailID() {
        return trailID;
    }

    public String getName() {
        return name;
    }

    public int getLength() {
        return length;
    }

    public int getElevation() {
        return elevation;
    }

    public int getDifficulty() {
        return difficulty;
    }
}

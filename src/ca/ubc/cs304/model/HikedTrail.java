package ca.ubc.cs304.model;

import java.sql.Time;

public class HikedTrail {
    private int camperID;
    private int trailID;
    private float timeTaken;

    public HikedTrail(int camperID, int trailID, float timeTaken) {
        this.camperID = camperID;
        this.trailID = trailID;
        this.timeTaken = timeTaken;
    }

    public int getCamperID() {
        return camperID;
    }

    public int getTrailID() {
        return trailID;
    }

    public float getTimeTaken() {
        return timeTaken;
    }
}

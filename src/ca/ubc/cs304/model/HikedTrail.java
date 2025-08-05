package ca.ubc.cs304.model;

import java.sql.Time;

public class HikedTrail {
    private int camperID;
    private int trailID;
    private Time timeTaken;

    public HikedTrail(int camperID, int trailID, Time timeTaken) {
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

    public Time getTimeTaken() {
        return timeTaken;
    }
}

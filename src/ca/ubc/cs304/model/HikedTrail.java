package ca.ubc.cs304.model;

import java.sql.Time;

public class HikedTrail {
    private int userID;
    private int trailID;
    private Time timeTaken;

    public HikedTrail(int userID, int trailID, Time timeTaken) {
        this.userID = userID;
        this.trailID = trailID;
        this.timeTaken = timeTaken;
    }

    public int getUserID() {
        return userID;
    }

    public int getTrailID() {
        return trailID;
    }

    public Time getTimeTaken() {
        return timeTaken;
    }
}

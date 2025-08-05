package ca.ubc.cs304.model;

import java.sql.Time;
import java.sql.Date;


public class LengthElevationTime {
    private int length;
    private int elevation;
    private int estimatedTime;

    public LengthElevationTime(int length, int elevation, int estimatedTime) {
        this.length = length;
        this.elevation = elevation;
        this.estimatedTime = estimatedTime;
    }

    public int getLength() {
        return length;
    }

    public int getElevation() {
        return elevation;
    }

    public int getEstimatedTime() {
        return estimatedTime;
    }
}

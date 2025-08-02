package ca.ubc.cs304.model;

import java.sql.Time;

public class LengthElevationTime {
    private int length;
    private int elevation;
    private Time estimatedTime;

    public LengthElevationTime(int length, int elevation, Time estimatedTime) {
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

    public Time getEstimatedTime() {
        return estimatedTime;
    }
}

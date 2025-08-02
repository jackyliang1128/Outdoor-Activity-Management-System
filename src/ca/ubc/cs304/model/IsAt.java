package ca.ubc.cs304.model;

public class IsAt {
    private int trailID;
    private float latitude;
    private float longitude;

    public IsAt(int trailID, float latitude, float longitude) {
        this.trailID = trailID;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public int getTrailID() {
        return trailID;
    }

    public float getLatitude() {
        return latitude;
    }

    public float getLongitude() {
        return longitude;
    }
}

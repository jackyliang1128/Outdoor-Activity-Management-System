package ca.ubc.cs304.model;

import java.sql.Date;

public class SleepsAt {
    private int camperID;
    private float latitude;
    private float longitude;
    private Date checkInDate;
    private Date checkOutDate;

    public SleepsAt(int camperID, float latitude, float longitude, Date checkInDate, Date checkOutDate) {
        this.camperID = camperID;
        this.latitude = latitude;
        this.longitude = longitude;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public int getCamperID() {
        return camperID;
    }

    public float getLatitude() {
        return latitude;
    }

    public float getLongitude() {
        return longitude;
    }

    public Date getCheckInDate() {
        return checkInDate;
    }

    public Date getCheckOutDate() {
        return checkOutDate;
    }
}

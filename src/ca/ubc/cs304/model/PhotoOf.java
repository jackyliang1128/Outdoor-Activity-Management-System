package ca.ubc.cs304.model;

import java.sql.Date;

public class PhotoOf {
    private float latitude;
    private float longitude;
    private int photoID;
    private int resX;
    private int resY;
    private int iso;
    private float fValue;
    private Date uploadDate;

    public PhotoOf(int photoID, float latitude, float longitude, int resX, int resY, int iso, float fValue, Date uploadDate) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.photoID = photoID;
        this.resX = resX;
        this.resY = resY;
        this.iso = iso;
        this.fValue = fValue;
        this.uploadDate = uploadDate;
    }

    public float getLatitude() {
        return latitude;
    }

    public float getLongitude() {
        return longitude;
    }

    public int getPhotoID() {
        return photoID;
    }

    public int getResX() {
        return resX;
    }

    public int getResY() {
        return resY;
    }

    public int getIso() {
        return iso;
    }

    public float getFValue() {
        return fValue;
    }

    public Date getUploadDate() {
        return uploadDate;
    }
}

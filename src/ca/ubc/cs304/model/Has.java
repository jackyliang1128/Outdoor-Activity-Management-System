package ca.ubc.cs304.model;

import java.sql.Date;

public class Has {
    private int photographerID;
    private int cameraID;
    private Date purchaseDate;

    public Has(int photographerID, int cameraID, Date purchaseDate) {
        this.photographerID = photographerID;
        this.cameraID = cameraID;
        this.purchaseDate = purchaseDate;
    }

    public int getPhotographerID() {
        return photographerID;
    }

    public int getCameraID() {
        return cameraID;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }
}

package ca.ubc.cs304.model;

public class Takes {
    private int photographerID;
    private int photoID;

    public Takes(int photographerID, int photoID) {
        this.photographerID = photographerID;
        this.photoID = photoID;
    }

    public int getPhotographerID() {
        return photographerID;
    }

    public int getPhotoID() {
        return photoID;
    }
}

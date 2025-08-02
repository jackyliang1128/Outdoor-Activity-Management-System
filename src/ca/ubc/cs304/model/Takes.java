package ca.ubc.cs304.model;

public class Takes {
    private int userID;
    private int photoID;

    public Takes(int userID, int photoID) {
        this.userID = userID;
        this.photoID = photoID;
    }

    public int getUserID() {
        return userID;
    }

    public int getPhotoID() {
        return photoID;
    }
}

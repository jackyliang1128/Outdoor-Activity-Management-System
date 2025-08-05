package ca.ubc.cs304.model;

import java.sql.Timestamp;
import java.sql.Time;

public class Review {
    private int reviewID;
    private String title;
    private String body;
    private int camperID;
    private Timestamp timestamp;
    private int trailID;
    private int score;

    public Review(int reviewID, String title, String body, int camperID, Timestamp timestamp, int trailID, int score) {
        this.reviewID = reviewID;
        this.title = title;
        this.body = body;
        this.camperID = camperID;
        this.timestamp = timestamp;
        this.trailID = trailID;
        this.score = score;
    }

    public int getReviewID() {
        return reviewID;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public int getCamperID() {
        return camperID;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public int getTrailID() {
        return trailID;
    }

    public int getScore() {
        return score;
    }
}

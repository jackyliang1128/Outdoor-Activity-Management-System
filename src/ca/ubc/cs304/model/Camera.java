package ca.ubc.cs304.model;

public class Camera {
    private int cameraID;
    private String brand;
    private String model;
    private String resolution;

    public Camera(int cameraID, String brand, String model, String resolution) {
        this.cameraID = cameraID;
        this.brand = brand;
        this.model = model;
        this.resolution = resolution;
    }

    public int getCameraID() {
        return cameraID;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getResolution() {
        return resolution;
    }


}

package ca.ubc.cs304.model;

public class TempHumidityLocation {
    private float temp;
    private int humidity;
    private float latitude;

    public TempHumidityLocation(float temp, int humidity, float latitude) {
        this.temp = temp;
        this.humidity = humidity;
        this.latitude = latitude;
    }

    public float getTemp() {
        return temp;
    }

    public int getHumidity() {
        return humidity;
    }

    public float getLatitude() {
        return latitude;
    }
}

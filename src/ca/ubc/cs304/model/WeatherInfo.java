package ca.ubc.cs304.model;

import java.sql.Date;
import java.sql.Time;

public class WeatherInfo {
    private int weatherID;
    private float longitude;
    private float temp;
    private int humidity;
    private Date time;

    public WeatherInfo(int weatherID, float longitude, float temp, int humidity, Date time) {
        this.weatherID = weatherID;
        this.longitude = longitude;
        this.temp = temp;
        this.humidity = humidity;
        this.time = time;
    }

    public int getWeatherID() {
        return weatherID;
    }

    public float getLongitude() {
        return longitude;
    }

    public float getTemp() {
        return temp;
    }

    public int getHumidity() {
        return humidity;
    }

    public Date getTime() {
        return time;
    }
}

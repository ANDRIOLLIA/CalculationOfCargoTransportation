package org.example.model;

import java.util.Map;

public class Departure {

    private double longitude;
    private double latitude;

    public Departure() {
    }

    public Departure(double longitude, double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public static Departure fromMapToDeparture(Map<String, Object> mapDeparture) {
        double latitude = (double) mapDeparture.get("latitude");
        double longitude = (double) mapDeparture.get("longitude");
        Departure departure = new Departure(latitude, longitude);
        return departure;
    }

    @Override
    public String toString() {
        return "Departure{" +
                "longitude=" + longitude +
                ", latitude=" + latitude +
                '}';
    }
}

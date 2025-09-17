package org.example.model;

import java.util.Map;

public class Departure {
    private double latitude;
    private double longitude;

    public Departure() {};

    public Departure(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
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
                "latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}
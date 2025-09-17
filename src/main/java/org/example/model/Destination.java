package org.example.model;

import java.util.Map;

public class Destination {
    private double latitude;
    private double longitude;

    public Destination() {};

    public Destination(double latitude, double longitude) {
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

    public static Destination fromMapToDestination(Map<String, Object> mapDestination) {
        double latitude = (double) mapDestination.get("latitude");
        double longitude = (double) mapDestination.get("longitude");
        Destination destination = new Destination(latitude, longitude);
        return destination;
    }

    @Override
    public String toString() {
        return "Destination{" +
                "latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}
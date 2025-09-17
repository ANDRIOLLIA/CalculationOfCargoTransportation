package org.example.model;

import java.util.Map;

public class Destination {
    private double longitude;
    private double latitude;

    public Destination() {
    }

    public Destination(double longitude, double latitude) {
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

    public static Destination fromMapToDestination(Map<String, Object> mapDestination) {
        double latitude = (double) mapDestination.get("latitude");
        double longitude = (double) mapDestination.get("longitude");
        Destination destination = new Destination(latitude, longitude);
        return destination;
    }

    @Override
    public String toString() {
        return "Destination{" +
                "longitude=" + longitude +
                ", latitude=" + latitude +
                '}';
    }
}

package com.example.sdt101_hw4.package_2;

import java.time.LocalDateTime;

public class LocationMessage extends BaseMessage {
    private final double lat;
    private final double lon;

    public LocationMessage(String author, double lat, double lon) {
        super(author, "Location");
        this.lat = lat;
        this.lon = lon;
    }

    public LocationMessage(LocalDateTime date, String author, double lat, double lon) {
        super(date, author, "Location");
        this.lat = lat;
        this.lon = lon;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

    @Override
    public String render() {
        return header() + "\n" + "Location: " + lat + ", " + lon;
    }
}
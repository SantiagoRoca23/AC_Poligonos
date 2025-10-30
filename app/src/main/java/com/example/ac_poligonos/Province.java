package com.example.ac_poligonos;

import com.google.android.gms.maps.model.LatLng;

public class Province {
    private final String name;
    private final LatLng location;

    public Province(String name, LatLng location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public LatLng getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return name;
    }
}



package com.example.ac_poligonos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;

import java.util.ArrayList;
import java.util.List;

public class MapHostFragment extends Fragment implements OnMapReadyCallback {

    private GoogleMap googleMap;
    private Polygon polygon;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map_host, container, false);
        FragmentManager fm = getChildFragmentManager();
        SupportMapFragment mapFragment = (SupportMapFragment) fm.findFragmentById(R.id.map);
        if (mapFragment == null) {
            FragmentTransaction ft = fm.beginTransaction();
            mapFragment = SupportMapFragment.newInstance();
            ft.replace(R.id.map, mapFragment).commit();
        }
        mapFragment.getMapAsync(this);
        return view;
    }

    @Override
    public void onMapReady(@NonNull GoogleMap gMap) {
        googleMap = gMap;
        LatLng scz = new LatLng(-17.7833, -63.1821);
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(scz, 6.0f));
        googleMap.getUiSettings().setCompassEnabled(false);
        googleMap.getUiSettings().setMapToolbarEnabled(false);
        googleMap.setTrafficEnabled(false);
        googleMap.setBuildingsEnabled(false);
    }

    public void addMarker(String title, LatLng location) {
        if (googleMap == null) return;
        googleMap.addMarker(new MarkerOptions()
                .position(location)
                .title(title)
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));
        // Evitar animaciones constantes para ahorrar datos en conexiones lentas
    }

    public void drawPolygon(List<LatLng> points) {
        if (googleMap == null || points == null || points.size() < 3) return;
        if (polygon != null) polygon.remove();
        PolygonOptions options = new PolygonOptions()
                .addAll(new ArrayList<>(points))
                .strokeWidth(5f)
                .strokeColor(0xFF1E88E5) // azul
                .fillColor(0x551E88E5);  // azul con transparencia
        polygon = googleMap.addPolygon(options);
    }
}



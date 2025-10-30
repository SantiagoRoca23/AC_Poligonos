package com.example.ac_poligonos;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.model.LatLng;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ProvinceSelectorFragment.OnProvinceInteractionListener {

    private MapHostFragment mapHostFragment;
    private final List<LatLng> selectedPoints = new ArrayList<>();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState == null) {
            ProvinceSelectorFragment selectorFragment = new ProvinceSelectorFragment();
            mapHostFragment = new MapHostFragment();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_top, selectorFragment)
                    .replace(R.id.fragment_container_bottom, mapHostFragment)
                    .commit();
        } else {
            mapHostFragment = (MapHostFragment) getSupportFragmentManager().findFragmentById(R.id.fragment_container_bottom);
        }
    }

    @Override
    public void onProvinceSelected(String name, LatLng location) {
        selectedPoints.add(location);
        if (mapHostFragment != null) {
            mapHostFragment.addMarker(name, location);
        }
    }

    @Override
    public void onDrawPolygonRequested() {
        if (mapHostFragment != null && selectedPoints.size() >= 3) {
            List<LatLng> hull = computeConvexHull(selectedPoints);
            mapHostFragment.drawPolygon(hull);
        }
    }

    // Convex hull (Graham scan) para evitar polígonos auto-intersectados
    private List<LatLng> computeConvexHull(List<LatLng> points) {
        if (points.size() <= 3) return new ArrayList<>(points);
        List<LatLng> pts = new ArrayList<>(points);
        // 1) punto con menor latitud (y), si empata menor longitud (x)
        LatLng p0 = pts.get(0);
        for (LatLng p : pts) {
            if (p.latitude < p0.latitude || (p.latitude == p0.latitude && p.longitude < p0.longitude)) {
                p0 = p;
            }
        }
        final LatLng anchor = p0;
        // 2) ordenar por ángulo polar respecto a p0
        pts.sort((a, b) -> {
            if (a == anchor) return -1;
            if (b == anchor) return 1;
            double angA = Math.atan2(a.latitude - anchor.latitude, a.longitude - anchor.longitude);
            double angB = Math.atan2(b.latitude - anchor.latitude, b.longitude - anchor.longitude);
            int cmp = Double.compare(angA, angB);
            if (cmp != 0) return cmp;
            // si mismo ángulo, ordenar por distancia al anchor
            double da = squaredDist(anchor, a);
            double db = squaredDist(anchor, b);
            return Double.compare(da, db);
        });
        // 3) construir la envolvente
        List<LatLng> stack = new ArrayList<>();
        for (LatLng p : pts) {
            while (stack.size() >= 2 && cross(stack.get(stack.size()-2), stack.get(stack.size()-1), p) <= 0) {
                stack.remove(stack.size()-1);
            }
            stack.add(p);
        }
        return stack;
    }

    private double squaredDist(LatLng a, LatLng b) {
        double dx = a.longitude - b.longitude;
        double dy = a.latitude - b.latitude;
        return dx*dx + dy*dy;
    }

    private double cross(LatLng o, LatLng a, LatLng b) {
        double ax = a.longitude - o.longitude;
        double ay = a.latitude - o.latitude;
        double bx = b.longitude - o.longitude;
        double by = b.latitude - o.latitude;
        return ax*by - ay*bx;
    }
}
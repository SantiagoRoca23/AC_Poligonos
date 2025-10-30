package com.example.ac_poligonos;

import com.google.android.gms.maps.model.LatLng;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProvinceData {
    public static List<Province> getSantaCruzProvinces() {
        // Coordenadas aproximadas de capitales provinciales
        return new ArrayList<>(Arrays.asList(
                new Province("Andrés Ibáñez", new LatLng(-17.7833, -63.1821)), // Santa Cruz de la Sierra
                new Province("Warnes", new LatLng(-17.5167, -63.1667)), // Warnes
                new Province("Ichilo", new LatLng(-17.3333, -63.3833)), // Buena Vista aprox
                new Province("Sara", new LatLng(-17.4000, -63.2167)), // Portachuelo aprox
                new Province("Obispo Santistevan", new LatLng(-17.3500, -63.2500)), // Montero aprox
                new Province("Ñuflo de Chávez", new LatLng(-16.2333, -62.4333)), // Concepción aprox
                new Province("Chiquitos", new LatLng(-17.8667, -60.7667)), // San José de Chiquitos
                new Province("Ángel Sandoval", new LatLng(-16.3667, -58.4000)), // San Matías aprox
                new Province("Germán Busch", new LatLng(-18.4833, -59.8167)), // Puerto Suárez aprox
                new Province("Cordillera", new LatLng(-18.3500, -63.3667)), // Camiri aprox
                new Province("Vallegrande", new LatLng(-18.4900, -64.1060)), // Vallegrande
                new Province("Florida", new LatLng(-18.8167, -63.8833)), // Samaipata aprox
                new Province("Caballero", new LatLng(-18.9500, -64.2000)), // Comarapa aprox
                new Province("Guarayos", new LatLng(-15.8833, -63.2833)), // Ascensión de Guarayos aprox
                new Province("Velasco", new LatLng(-16.3667, -60.9667)) // San Ignacio de Velasco aprox
        ));
    }
}



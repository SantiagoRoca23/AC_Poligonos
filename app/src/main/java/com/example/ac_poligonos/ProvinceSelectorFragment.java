package com.example.ac_poligonos;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.AdapterView;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.gms.maps.model.LatLng;

import java.util.ArrayList;
import java.util.List;

public class ProvinceSelectorFragment extends Fragment {

    public interface OnProvinceInteractionListener {
        void onProvinceSelected(String name, LatLng location);
        void onDrawPolygonRequested();
    }

    private OnProvinceInteractionListener listener;
    private Spinner spinner;
    private Button drawButton;
    private ArrayAdapter<Province> adapter;
    private final List<Province> provinceList = new ArrayList<>();

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnProvinceInteractionListener) {
            listener = (OnProvinceInteractionListener) context;
        } else {
            throw new IllegalStateException("Activity must implement OnProvinceInteractionListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_province_selector, container, false);
        spinner = view.findViewById(R.id.spinnerProvinces);
        drawButton = view.findViewById(R.id.buttonDrawPolygon);

        provinceList.clear();
        // Placeholder para mejor UX
        provinceList.add(new Province("Seleccione provincia...", null));
        provinceList.addAll(ProvinceData.getSantaCruzProvinces());

        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, provinceList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) return; // Ignorar placeholder
                Province selected = adapter.getItem(position);
                if (selected != null && selected.getLocation() != null) {
                    if (listener != null) {
                        listener.onProvinceSelected(selected.getName(), selected.getLocation());
                    }
                    adapter.remove(selected);
                    adapter.notifyDataSetChanged();
                    spinner.setSelection(0); // Volver al placeholder
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        drawButton.setOnClickListener(v -> {
            if (listener != null) listener.onDrawPolygonRequested();
        });

        return view;
    }
}



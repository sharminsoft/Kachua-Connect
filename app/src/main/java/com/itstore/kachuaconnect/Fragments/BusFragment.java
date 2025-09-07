package com.itstore.kachuaconnect.Fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.itstore.kachuaconnect.Adapters.BusAdapter;

import com.itstore.kachuaconnect.ModelClasses.LongTransportModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.List;

public class BusFragment extends Fragment {

    private RecyclerView busRecyclerView;
    private FirebaseFirestore firestore;
    private BusAdapter busAdapter;
    private List<LongTransportModel> busList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bus, container, false);

        // Initialize RecyclerView
        busRecyclerView = view.findViewById(R.id.busRecyclerView);
        busRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize Firestore and Data List
        firestore = FirebaseFirestore.getInstance();
        busList = new ArrayList<>();
        busAdapter = new BusAdapter(busList);
        busRecyclerView.setAdapter(busAdapter);

        // Fetch Data from Firestore
        fetchBusDetails();

        return view;
    }

    private void fetchBusDetails() {
        firestore.collection("Rentals")
                .document("Long Transport")
                .collection("BusDetails")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        busList.clear();
                        for (DocumentSnapshot snapshot : task.getResult()) {
                            LongTransportModel bus = snapshot.toObject(LongTransportModel.class);
                            busList.add(bus);
                        }
                        busAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(getContext(), "Failed to load data", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(getContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}

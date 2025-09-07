package com.itstore.kachuaconnect.Fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.itstore.kachuaconnect.Adapters.TransportAdapter;
import com.itstore.kachuaconnect.ModelClasses.TransportModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.List;


public class MicrobusAndPrivetCarFragment extends Fragment {


    RecyclerView microbus_recycler_view;
    FirebaseFirestore db;
    List<TransportModel> transportList;
    TransportAdapter transportAdapter;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_microbus_and_privet_car, container, false);

        microbus_recycler_view = view.findViewById(R.id.microbus_recycler_view);
        microbus_recycler_view.setLayoutManager(new LinearLayoutManager(getContext()));

        db = FirebaseFirestore.getInstance();
        transportList = new ArrayList<>();
        transportAdapter = new TransportAdapter(transportList);
        microbus_recycler_view.setAdapter(transportAdapter);

        loadCNGData();


        return view;
    }

    private void loadCNGData() {
        db.collection("Rentals")
                .document("Local Transport")
                .collection("Transport Details")
                .whereEqualTo("transportType", "সমাইক্রো বাস/প্রাইভেটকার")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    transportList.clear();
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        TransportModel transport = document.toObject(TransportModel.class);
                        transportList.add(transport);
                    }
                    transportAdapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "ডেটা লোড করতে ব্যর্থ।", Toast.LENGTH_SHORT).show();
                });
    }
}
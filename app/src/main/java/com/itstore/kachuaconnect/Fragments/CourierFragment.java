package com.itstore.kachuaconnect.Fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.DocumentSnapshot;
import com.itstore.kachuaconnect.Adapters.CourierAdapter;

import com.itstore.kachuaconnect.ModelClasses.CourierModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.List;

public class CourierFragment extends Fragment {

    RecyclerView courier_recycler_view;
    FirebaseFirestore firestore;
    List<CourierModel> courierList;
    CourierAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_courier, container, false);

        courier_recycler_view = view.findViewById(R.id.courier_recycler_view);
        courier_recycler_view.setLayoutManager(new LinearLayoutManager(getContext()));

        firestore = FirebaseFirestore.getInstance();
        courierList = new ArrayList<>();
        adapter = new CourierAdapter(courierList, getContext());

        courier_recycler_view.setAdapter(adapter);

        loadCouriers();

        return view;
    }

    private void loadCouriers() {
        firestore.collection("Rentals")
                .document("Courier Service").collection("Courier")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty()) {
                        courierList.clear();
                        for (DocumentSnapshot document : queryDocumentSnapshots.getDocuments()) {
                            CourierModel courier = document.toObject(CourierModel.class);
                            courierList.add(courier);
                        }
                        adapter.notifyDataSetChanged();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "Failed to load data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}

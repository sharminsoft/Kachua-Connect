package com.itstore.kachuaconnect.Fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.itstore.kachuaconnect.Adapters.BloodSonggothonAdapter;
import com.itstore.kachuaconnect.ModelClasses.BloodSonggothonModel;
import com.itstore.kachuaconnect.R;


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
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.List;

public class BloodSonggothonFragment extends Fragment {

    RecyclerView blood_songgothon_recycler_view;
    FirebaseFirestore firestore;
    BloodSonggothonAdapter adapter;
    List<BloodSonggothonModel> bloodSonggothonList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_blood_songgothon, container, false);

        blood_songgothon_recycler_view = view.findViewById(R.id.blood_songgothon_recycler_view);
        firestore = FirebaseFirestore.getInstance();
        bloodSonggothonList = new ArrayList<>();
        adapter = new BloodSonggothonAdapter(bloodSonggothonList);

        blood_songgothon_recycler_view.setLayoutManager(new LinearLayoutManager(getContext()));
        blood_songgothon_recycler_view.setAdapter(adapter);

        fetchBloodSonggothonData();

        return view;
    }

    private void fetchBloodSonggothonData() {
        firestore.collection("EmergencyContacts")
                .whereEqualTo("itemName", "Blood")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String documentId = document.getId();
                            firestore.collection("EmergencyContacts")
                                    .document(documentId)
                                    .collection("Blood Songgothon")
                                    .get()
                                    .addOnCompleteListener(subTask -> {
                                        if (subTask.isSuccessful()) {
                                            for (QueryDocumentSnapshot subDocument : subTask.getResult()) {
                                                BloodSonggothonModel model = subDocument.toObject(BloodSonggothonModel.class);
                                                bloodSonggothonList.add(model);
                                            }
                                            adapter.notifyDataSetChanged();
                                        }
                                    })
                                    .addOnFailureListener(e -> {
                                        Toast.makeText(getContext(), "Failed to fetch data", Toast.LENGTH_SHORT).show();
                                    });
                        }
                    } else {
                        Toast.makeText(getContext(), "No data found", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}

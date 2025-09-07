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
import com.itstore.kachuaconnect.Adapters.EducationalInstitutionAdapter;
import com.itstore.kachuaconnect.ModelClasses.EducationalInstitutionModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.List;


public class KintarGardenFragment extends Fragment {


    private RecyclerView kinter_garden_recycler_view;
    private EducationalInstitutionAdapter adapter;
    private final List<EducationalInstitutionModel> aliaMadrasaList = new ArrayList<>();
    private FirebaseFirestore firestore;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_kintar_garden, container, false);


        // Initialize views and Firestore
        kinter_garden_recycler_view = view.findViewById(R.id.kinter_garden_recycler_view);
        firestore = FirebaseFirestore.getInstance();

        // Setup RecyclerView
        kinter_garden_recycler_view.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new EducationalInstitutionAdapter(aliaMadrasaList);
        kinter_garden_recycler_view.setAdapter(adapter);

        // Load data from Firestore
        loadAliaMadrasaData();

        return view;
    }

    private void loadAliaMadrasaData() {
        firestore.collection("Education").document("SchoolCollage").collection("EducationalInstitutions")
                .whereEqualTo("type", "কিন্টার গার্ডেন") // "আলিয়া মাদ্রাসা"
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    aliaMadrasaList.clear(); // Clear previous data
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        EducationalInstitutionModel institution = document.toObject(EducationalInstitutionModel.class);
                        aliaMadrasaList.add(institution);
                    }
                    adapter.notifyDataSetChanged(); // Update RecyclerView
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getActivity(), "Data Unable to load", Toast.LENGTH_SHORT).show();
                });
    }
}
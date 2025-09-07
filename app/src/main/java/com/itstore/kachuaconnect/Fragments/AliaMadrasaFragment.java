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

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.itstore.kachuaconnect.Adapters.EducationalInstitutionAdapter;
import com.itstore.kachuaconnect.ModelClasses.EducationalInstitutionModel;
import com.itstore.kachuaconnect.R;
import java.util.ArrayList;
import java.util.List;

public class AliaMadrasaFragment extends Fragment {

    private RecyclerView aliaMadrasaRecyclerView;
    private EducationalInstitutionAdapter adapter;
    private final List<EducationalInstitutionModel> aliaMadrasaList = new ArrayList<>();
    private FirebaseFirestore firestore;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_alia_madrasa, container, false);

        // Initialize views and Firestore
        aliaMadrasaRecyclerView = view.findViewById(R.id.alia_madrasa_recycler_view);
        firestore = FirebaseFirestore.getInstance();

        // Setup RecyclerView
        aliaMadrasaRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new EducationalInstitutionAdapter(aliaMadrasaList);
        aliaMadrasaRecyclerView.setAdapter(adapter);

        // Load data from Firestore
        loadAliaMadrasaData();

        return view;
    }

    private void loadAliaMadrasaData() {
        firestore.collection("Education").document("SchoolCollage").collection("EducationalInstitutions")
                .whereEqualTo("type", "আলিয়া মাদ্রাসা") // "আলিয়া মাদ্রাসা"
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

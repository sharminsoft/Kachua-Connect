package com.itstore.kachuaconnect.Fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.itstore.kachuaconnect.Adapters.DonarAdapter;
import com.itstore.kachuaconnect.ModelClasses.DonarModel;
import com.itstore.kachuaconnect.R;


import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class BloodDonarFragment extends Fragment {

    RecyclerView donar_list_recycler_view;
    DonarAdapter donarAdapter;
    List<DonarModel> donarList;
    FirebaseFirestore firestore;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_blood_donar, container, false);

        donar_list_recycler_view = view.findViewById(R.id.donar_list_recycler_view);
        donar_list_recycler_view.setLayoutManager(new LinearLayoutManager(getContext()));

        donarList = new ArrayList<>();
        donarAdapter = new DonarAdapter(getContext(), donarList);
        donar_list_recycler_view.setAdapter(donarAdapter);

        firestore = FirebaseFirestore.getInstance();

        fetchDonarDetails();

        return view;
    }

    private void fetchDonarDetails() {
        firestore.collection("EmergencyContacts")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            // Check if the document contains itemName field and equals "Blood"
                            String itemName = document.getString("itemName");
                            if ("Blood".equals(itemName)) {
                                // Fetch the "Blood Donar" collection for this document
                                firestore.collection("EmergencyContacts")
                                        .document(document.getId())
                                        .collection("Blood Donar")
                                        .get()
                                        .addOnCompleteListener(innerTask -> {
                                            if (innerTask.isSuccessful()) {
                                                for (QueryDocumentSnapshot donarDoc : innerTask.getResult()) {
                                                    DonarModel donar = donarDoc.toObject(DonarModel.class);
                                                    donarList.add(donar);
                                                }
                                                donarAdapter.notifyDataSetChanged();
                                            }
                                        });
                            }
                        }
                    }
                });
    }



}

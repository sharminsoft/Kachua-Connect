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
import com.itstore.kachuaconnect.Adapters.DeliveryManAdapter;
import com.itstore.kachuaconnect.ModelClasses.DeliveryManModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.List;

public class DeliveryManFragment extends Fragment {

    RecyclerView delivery_man_recycler_view;
    FirebaseFirestore firestore;
    List<DeliveryManModel> deliveryManList;
    DeliveryManAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_delivery_man, container, false);

        delivery_man_recycler_view = view.findViewById(R.id.delivery_man_recycler_view);
        delivery_man_recycler_view.setLayoutManager(new LinearLayoutManager(getContext()));

        firestore = FirebaseFirestore.getInstance();
        deliveryManList = new ArrayList<>();
        adapter = new DeliveryManAdapter(deliveryManList, getContext());

        delivery_man_recycler_view.setAdapter(adapter);

        loadDeliveryMan();

        return view;
    }

    private void loadDeliveryMan() {
        firestore.collection("Rentals")
                .document("Courier Service")
                .collection("DeliveryMan")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty()) {
                        deliveryManList.clear();
                        for (DocumentSnapshot document : queryDocumentSnapshots.getDocuments()) {
                            DeliveryManModel deliveryMan = document.toObject(DeliveryManModel.class);
                            deliveryManList.add(deliveryMan);
                        }
                        adapter.notifyDataSetChanged();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "Failed to load data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}

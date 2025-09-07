package com.itstore.kachuaconnect.Fragments;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.itstore.kachuaconnect.Activitys.DeveloperInfoActivity;
import com.itstore.kachuaconnect.Adapters.HomeItemAdapter;
import com.itstore.kachuaconnect.Adapters.HomeSliderAdapter;
import com.itstore.kachuaconnect.ModelClasses.HomeItemModel;
import com.itstore.kachuaconnect.ModelClasses.HomeSliderModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    ImageView ic_info;

    private RecyclerView sliderRecyclerView;
    private HomeSliderAdapter sliderAdapter;
    private List<HomeSliderModel> featureImages;
    private Handler handler;
    private Runnable runnable;
    private int currentPosition = 0;
    private FirebaseFirestore firestore;

    private RecyclerView emergencyRecyclerView, educationRecyclerView, hospitalRecyclerView, rentalsRecyclerView, housingRecyclerView, mediaAndNewspaperRecyclerView, lawAndRegisterRecyclerView;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        sliderRecyclerView = view.findViewById(R.id.slider_recycler_view);

        // RecyclerView Initialization
        emergencyRecyclerView = view.findViewById(R.id.emargency_contact_recycler_view);
        educationRecyclerView = view.findViewById(R.id.education_recycler_view);
        hospitalRecyclerView = view.findViewById(R.id.hospital_helthcare_recycler_view);
        rentalsRecyclerView = view.findViewById(R.id.rentals_recycler_view);
        housingRecyclerView = view.findViewById(R.id.housing_recycler_view);
        mediaAndNewspaperRecyclerView = view.findViewById(R.id.media_newspaper_recycler_view);
        lawAndRegisterRecyclerView = view.findViewById(R.id.law_register_recycler_view);
        ic_info = view.findViewById(R.id.ic_info);

        featureImages = new ArrayList<>();
        firestore = FirebaseFirestore.getInstance();

        sliderAdapter = new HomeSliderAdapter(getContext(), featureImages);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);

        sliderRecyclerView.setLayoutManager(layoutManager);
        sliderRecyclerView.setAdapter(sliderAdapter);

        fetchSliderImages();



        setupRecyclerView(emergencyRecyclerView, "EmergencyContacts");
        setupRecyclerView(educationRecyclerView, "Education");
        setupRecyclerView(hospitalRecyclerView, "HospitalHealthcare");
        setupRecyclerView(rentalsRecyclerView, "Rentals");
        setupRecyclerView(housingRecyclerView, "HousingRepairs");
        setupRecyclerView(mediaAndNewspaperRecyclerView, "MediaAndNewspapers");
        setupRecyclerView(lawAndRegisterRecyclerView, "LawAndRegister");



        ic_info.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), DeveloperInfoActivity.class));
            }
        });

        return view;
    }


    private void setupRecyclerView(RecyclerView recyclerView, String collectionName) {
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        List<HomeItemModel> itemList = new ArrayList<>();
        HomeItemAdapter adapter = new HomeItemAdapter(getContext(), itemList);
        recyclerView.setAdapter(adapter);

        // Firestore Data Fetch
        firestore.collection(collectionName)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        itemList.clear();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            HomeItemModel item = document.toObject(HomeItemModel.class);
                            itemList.add(item);
                        }
                        adapter.notifyDataSetChanged();
                    }
                });

    }

    private void fetchSliderImages() {
        firestore.collection("Home Slider") // Replace with your Firestore collection name
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        featureImages.clear();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            HomeSliderModel model = document.toObject(HomeSliderModel.class);
                            featureImages.add(model);
                        }
                        sliderAdapter.notifyDataSetChanged();
                        autoScrollFeature(); // Start auto-scroll after data is loaded
                    } else {
                        Log.e("HomeFragment", "Error fetching data", task.getException());
                    }
                });
    }

    private void autoScrollFeature() {
        handler = new Handler();
        runnable = new Runnable() {
            @Override
            public void run() {
                if (currentPosition == featureImages.size()) {
                    currentPosition = 0;
                }
                sliderRecyclerView.smoothScrollToPosition(currentPosition++);
                handler.postDelayed(this, 3000); // Auto-scroll every 2 seconds
            }
        };
        handler.postDelayed(runnable, 3000);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
        }
    }
}

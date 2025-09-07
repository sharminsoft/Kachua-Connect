package com.itstore.kachuaconnect.Activitys;

import android.media.Image;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.tabs.TabLayout;
import com.itstore.kachuaconnect.Fragments.BusFragment;
import com.itstore.kachuaconnect.Fragments.CNGFragment;
import com.itstore.kachuaconnect.Fragments.LonchFragment;
import com.itstore.kachuaconnect.Fragments.MicrobusAndPrivetCarFragment;
import com.itstore.kachuaconnect.Fragments.MishukAutoRikshaFragment;
import com.itstore.kachuaconnect.Fragments.MotorcycleFragment;
import com.itstore.kachuaconnect.Fragments.TrainFragment;
import com.itstore.kachuaconnect.R;

public class LongDistanceTransportActivity extends AppCompatActivity {

    ImageView backButton, searchButton;
    TabLayout tabLayout;
    FrameLayout longDistanceTransportFrameLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_long_distance_transport);

        backButton = findViewById(R.id.back_btn);
        searchButton = findViewById(R.id.search_btn);
        tabLayout = findViewById(R.id.tab_layout);
        longDistanceTransportFrameLayout = findViewById(R.id.longDistanceTransportFrameLayout);

        backButton.setOnClickListener(v -> finish());

        initializeTabs();


    }

    private void initializeTabs() {
        // Set default fragment
        replaceFragment(new BusFragment());

        // Tab selection listener
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0:
                        replaceFragment(new BusFragment());
                        break;
                    case 1:
                        replaceFragment(new TrainFragment());
                        break;
                    case 2:
                        replaceFragment(new LonchFragment());
                        break;
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.longDistanceTransportFrameLayout, fragment);
        fragmentTransaction.commit();
    }
}
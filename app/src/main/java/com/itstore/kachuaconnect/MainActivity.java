package com.itstore.kachuaconnect;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.itstore.kachuaconnect.Activitys.ProfileActivity;
import com.itstore.kachuaconnect.Fragments.CommunityFragment;
import com.itstore.kachuaconnect.Fragments.HomeFragment;
import com.itstore.kachuaconnect.Fragments.TourismFragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Default Fragment
        loadFragment(new HomeFragment());

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();
            if (itemId == R.id.bnav_home) {
                selectedFragment = new HomeFragment();
            } else if (itemId == R.id.bnav_tourism) {
                selectedFragment = new TourismFragment();
            } else if (itemId == R.id.bnav_community) {
                selectedFragment = new CommunityFragment();
            } else if (itemId == R.id.bnav_profile) {
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
            if (selectedFragment != null) {
                loadFragment(selectedFragment);
            }
            return true;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}

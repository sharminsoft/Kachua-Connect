package com.itstore.kachuaconnect.Activitys;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.itstore.kachuaconnect.Fragments.CNGFragment;
import com.itstore.kachuaconnect.Fragments.MicrobusAndPrivetCarFragment;
import com.itstore.kachuaconnect.Fragments.MishukAutoRikshaFragment;
import com.itstore.kachuaconnect.Fragments.MotorcycleFragment;
import com.itstore.kachuaconnect.R;

import java.util.HashMap;
import java.util.Map;

public class LocalTransportActivity extends AppCompatActivity {

    private FloatingActionButton addTransportButton;
    private ImageView backButton, searchButton;
    private TabLayout tabLayout;
    private Uri selectedImageUri;
    private ActivityResultLauncher<Intent> imagePickerLauncher;
    private ActivityResultLauncher<String> permissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_local_transport);

        // Initialize UI components
        addTransportButton = findViewById(R.id.addLocalTransportFloatingActionButton);
        backButton = findViewById(R.id.back_btn);
        searchButton = findViewById(R.id.search_btn);
        tabLayout = findViewById(R.id.tab_layout);

        // Back button click listener
        backButton.setOnClickListener(v -> finish());

        // Add transport dialog
        addTransportButton.setOnClickListener(v -> showAddTransportDialog());

        // Initialize image pickers
        initializeImagePickers();

        // Setup tabs and fragments
        initializeTabs();
    }

    private void initializeTabs() {
        // Set default fragment
        replaceFragment(new MicrobusAndPrivetCarFragment());

        // Tab selection listener
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0:
                        replaceFragment(new MicrobusAndPrivetCarFragment());
                        break;
                    case 1:
                        replaceFragment(new CNGFragment());
                        break;
                    case 2:
                        replaceFragment(new MishukAutoRikshaFragment());
                        break;
                    case 3:
                        replaceFragment(new MotorcycleFragment());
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
        fragmentTransaction.replace(R.id.localTransportFrameLayout, fragment);
        fragmentTransaction.commit();
    }

    private void showAddTransportDialog() {
        // Build and show dialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_transport, null);
        builder.setView(dialogView);

        // Initialize dialog UI components
        ImageView transportImage = dialogView.findViewById(R.id.transportImage);
        Spinner transportTypeSpinner = dialogView.findViewById(R.id.transportTypeSpinner);
        EditText nameEditText = dialogView.findViewById(R.id.nameEditText);
        EditText addressEditText = dialogView.findViewById(R.id.addressEditText);
        EditText phoneEditText = dialogView.findViewById(R.id.phoneEditText);
        Button submitButton = dialogView.findViewById(R.id.submitButton);

        // Setup spinner
        String[] transportTypes = { "যানবাহন সমূহ", "মাইক্রো বাস/প্রাইভেটকার", "সি এন জি", "মিশুক/অটো রিকশা", "মোটর সাইকেল"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, transportTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        transportTypeSpinner.setAdapter(adapter);

        // Image selection
        transportImage.setOnClickListener(v -> pickImage());

        // Submit button
        submitButton.setOnClickListener(v -> {
            String transportType = transportTypeSpinner.getSelectedItem().toString();
            String name = nameEditText.getText().toString().trim();
            String address = addressEditText.getText().toString().trim();
            String phone = phoneEditText.getText().toString().trim();

            if (selectedImageUri == null) {
                Toast.makeText(this, "দয়া করে একটি ছবি নির্বাচন করুন।", Toast.LENGTH_SHORT).show();
                return;
            }

            if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "সকল তথ্য পূরণ করুন।", Toast.LENGTH_SHORT).show();
                return;
            }

            if (transportType.equals("যানবাহন সমূহ")) {
                Toast.makeText(this, "যানবাহন নির্বাচন করুন।", Toast.LENGTH_SHORT).show();
                return;
            }

            uploadTransportDetails(transportType, name, address, phone);
        });

        builder.create().show();
    }

    private void pickImage() {
        // Request permission based on Android version
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(android.Manifest.permission.READ_MEDIA_IMAGES);
        } else {
            permissionLauncher.launch(android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }
    }

    private void initializeImagePickers() {
        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        selectedImageUri = result.getData().getData();
                    }
                });

        permissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        imagePickerLauncher.launch(intent);
                    } else {
                        Toast.makeText(this, "পারমিশন ডিনাইড।", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void uploadTransportDetails(String transportType, String name, String address, String phone) {
        FirebaseStorage storage = FirebaseStorage.getInstance();
        StorageReference storageRef = storage.getReference().child("local_transport_images/" + System.currentTimeMillis() + ".jpg");

        storageRef.putFile(selectedImageUri)
                .addOnSuccessListener(taskSnapshot -> storageRef.getDownloadUrl().addOnSuccessListener(uri -> {
                    saveDetailsToFirestore(transportType, name, address, phone, uri.toString());
                }).addOnFailureListener(e -> Toast.makeText(this, "ছবি লোড করতে সমস্যা হয়েছে।", Toast.LENGTH_SHORT).show()))
                .addOnFailureListener(e -> Toast.makeText(this, "ছবি আপলোড করতে সমস্যা হয়েছে।", Toast.LENGTH_SHORT).show());
    }

    private void saveDetailsToFirestore(String transportType, String name, String address, String phone, String imageUrl) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        Map<String, Object> transportDetails = new HashMap<>();
        transportDetails.put("transportType", transportType);
        transportDetails.put("name", name);
        transportDetails.put("address", address);
        transportDetails.put("phone", phone);
        transportDetails.put("imageUrl", imageUrl);

        db.collection("Rentals")
                .document("Local Transport")
                .collection("Transport Details")
                .add(transportDetails)
                .addOnSuccessListener(documentReference -> Toast.makeText(this, "তথ্য সংরক্ষণ হয়েছে।", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(this, "তথ্য সংরক্ষণে ব্যর্থ।", Toast.LENGTH_SHORT).show());
    }
}

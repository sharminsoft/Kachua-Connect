package com.itstore.kachuaconnect.Activitys;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.itstore.kachuaconnect.Adapters.HouseRentAdapter;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class HouseRentActivity extends AppCompatActivity {

    FloatingActionButton addHouseRent_floatingActionButton;
    RecyclerView houseList_recyclerView;
    ImageView back_btn, search_btn;
    Uri selectedImageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_house_rent);

        // Initializing views
        addHouseRent_floatingActionButton = findViewById(R.id.addHouseRent_floatingActionButton);
        houseList_recyclerView = findViewById(R.id.houseList_recyclerView);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);

        // RecyclerView setup
        houseList_recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Back button functionality
        back_btn.setOnClickListener(v -> finish());

        // Floating Action Button Click Listener
        addHouseRent_floatingActionButton.setOnClickListener(v -> showAddHouseDialog());
        
        loadHouseRentData();
    }

    private void loadHouseRentData() {
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();

        // Reference to "Rentals/House Rent/RentHouse Details"
        firestore.collection("Rentals")
                .document("House Rent")
                .collection("RentHouse Details")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty()) {
                        List<Map<String, Object>> houseRentList = new ArrayList<>();

                        // Iterating through the documents
                        queryDocumentSnapshots.forEach(documentSnapshot -> {
                            Map<String, Object> houseData = documentSnapshot.getData();
                            houseRentList.add(houseData);
                        });

                        // Setup RecyclerView with adapter
                        HouseRentAdapter adapter = new HouseRentAdapter(houseRentList);
                        houseList_recyclerView.setAdapter(adapter);
                    } else {
                        Toast.makeText(this, "No data available!", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to load data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }


    private void showAddHouseDialog() {
        // Create a custom dialog
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_house, null);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        // Initializing dialog views
        EditText houseType = dialogView.findViewById(R.id.house_type_editText);
        EditText houseAddress = dialogView.findViewById(R.id.house_address_editText);
        EditText houseDetails = dialogView.findViewById(R.id.house_details_editText);
        EditText houseContactNumber = dialogView.findViewById(R.id.house_contact_editText);
        ImageView selectedImagePreview = dialogView.findViewById(R.id.selected_image_preview);
        View selectImageButton = dialogView.findViewById(R.id.select_image_button);
        View addButton = dialogView.findViewById(R.id.add_button);

        // Image selection button
        selectImageButton.setOnClickListener(v -> openImagePicker());

        // Add button click listener
        addButton.setOnClickListener(v -> {
            String type = houseType.getText().toString().trim();
            String address = houseAddress.getText().toString().trim();
            String details = houseDetails.getText().toString().trim();
            String contact = houseContactNumber.getText().toString().trim();

            if (selectedImageUri == null || type.isEmpty() || address.isEmpty() || contact.isEmpty()|| details.isEmpty()) {
                Toast.makeText(HouseRentActivity.this, "All fields are required!", Toast.LENGTH_SHORT).show();
                return;
            }

            uploadHouseToFirestore(type, address, contact, details, selectedImageUri, dialog);
        });

        dialog.show();
    }

    private void openImagePicker() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermission.launch(android.Manifest.permission.READ_MEDIA_IMAGES);
        } else {
            requestPermission.launch(android.Manifest.permission.READ_EXTERNAL_STORAGE);
        }
    }

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                }
            });

    private final ActivityResultLauncher<String> requestPermission = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    imagePickerLauncher.launch(intent);
                } else {
                    Toast.makeText(HouseRentActivity.this, "Permission Denied", Toast.LENGTH_SHORT).show();
                }
            });

    private void uploadHouseToFirestore(String type, String address, String contact, String details, Uri imageUri, AlertDialog dialog) {
        FirebaseStorage storage = FirebaseStorage.getInstance();
        StorageReference storageReference = storage.getReference("HouseImages").child(UUID.randomUUID().toString());

        storageReference.putFile(imageUri).addOnSuccessListener(taskSnapshot -> {
            storageReference.getDownloadUrl().addOnSuccessListener(uri -> {
                Map<String, Object> houseData = new HashMap<>();
                houseData.put("type", type);
                houseData.put("address", address);
                houseData.put("contact", contact);
                houseData.put("details", details);
                houseData.put("imageUrl", uri.toString());

                FirebaseFirestore.getInstance().collection("Rentals")
                        .document("House Rent")
                        .collection("RentHouse Details")
                        .add(houseData)
                        .addOnSuccessListener(documentReference -> {
                            Toast.makeText(HouseRentActivity.this, "House added successfully!", Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                        })
                        .addOnFailureListener(e -> Toast.makeText(HouseRentActivity.this, "Failed to add house.", Toast.LENGTH_SHORT).show());
            });
        }).addOnFailureListener(e -> Toast.makeText(HouseRentActivity.this, "Image upload failed.", Toast.LENGTH_SHORT).show());
    }
}

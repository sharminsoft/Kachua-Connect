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
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.itstore.kachuaconnect.Adapters.HotelAndRestHouseAdapter;
import com.itstore.kachuaconnect.Adapters.HouseRentAdapter;
import com.itstore.kachuaconnect.ModelClasses.HotelAndRestHouseModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class HotelAndRestHouseActivity extends AppCompatActivity {

    private FloatingActionButton addHouseRentFloatingActionButton;
    private RecyclerView hotelList_recyclerView;
    private ImageView backButton, searchButton;
    private Uri selectedImageUri;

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
                    Toast.makeText(HotelAndRestHouseActivity.this, "Permission Denied", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotel_and_rest_house);

        initializeViews();
        setListeners();
        loadHotelAndRestHouseData();
    }

    private void initializeViews() {
        addHouseRentFloatingActionButton = findViewById(R.id.addHotelAndRestHouse_floatingActionButton);
        hotelList_recyclerView = findViewById(R.id.hotelList_recyclerView);
        backButton = findViewById(R.id.back_btn);
        searchButton = findViewById(R.id.search_btn);
    }

    private void setListeners() {
        backButton.setOnClickListener(v -> finish());

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HotelAndRestHouseActivity.this, SearchActivity.class);
                startActivity(intent);
            }
        });

        addHouseRentFloatingActionButton.setOnClickListener(v -> showAddHotelDialog());
    }

    private void loadHotelAndRestHouseData() {
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();

        firestore.collection("Rentals")
                .document("Rest House and Hotel")
                .collection("HotelAndRestHouseDetails")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty()) {
                        List<HotelAndRestHouseModel> hotelRentList = new ArrayList<>();

                        queryDocumentSnapshots.forEach(documentSnapshot -> {
                            HotelAndRestHouseModel hotelModel = documentSnapshot.toObject(HotelAndRestHouseModel.class);
                            hotelRentList.add(hotelModel);
                        });

                        HotelAndRestHouseAdapter adapter = new HotelAndRestHouseAdapter(hotelRentList);
                        hotelList_recyclerView.setAdapter(adapter);
                    } else {
                        Toast.makeText(this, "No data available!", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to load data: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void showAddHotelDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_hotel, null);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        EditText hotelName = dialogView.findViewById(R.id.hotel_name_editText);
        EditText hotelAddress = dialogView.findViewById(R.id.hotel_address_editText);
        EditText hotelDetails = dialogView.findViewById(R.id.hotel_details_editText);
        EditText hotelContactNumber = dialogView.findViewById(R.id.hotel_contact_editText);
        ImageView selectImageView = dialogView.findViewById(R.id.select_image_view);
        View addButton = dialogView.findViewById(R.id.add_button);

        selectImageView.setOnClickListener(v -> openImagePicker());

        addButton.setOnClickListener(v -> {
            String name = hotelName.getText().toString().trim();
            String address = hotelAddress.getText().toString().trim();
            String details = hotelDetails.getText().toString().trim();
            String contact = hotelContactNumber.getText().toString().trim();

            if (name.isEmpty() || address.isEmpty() || details.isEmpty() || contact.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedImageUri == null) {
                Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
                return;
            }

            uploadHouseToFirestore(name, address, contact, details, selectedImageUri, dialog);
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

    private void uploadHouseToFirestore(String name, String address, String contact, String details, Uri imageUri, AlertDialog dialog) {
        FirebaseStorage storage = FirebaseStorage.getInstance();
        StorageReference storageReference = storage.getReference("HotelImages").child(UUID.randomUUID().toString());

        storageReference.putFile(imageUri).addOnSuccessListener(taskSnapshot ->
                storageReference.getDownloadUrl().addOnSuccessListener(uri -> {
                    Map<String, Object> houseData = new HashMap<>();
                    houseData.put("name", name);
                    houseData.put("address", address);
                    houseData.put("contact", contact);
                    houseData.put("details", details);
                    houseData.put("imageUrl", uri.toString());

                    FirebaseFirestore.getInstance().collection("Rentals")
                            .document("Rest House and Hotel")
                            .collection("HotelAndRestHouseDetails")
                            .add(houseData)
                            .addOnSuccessListener(documentReference -> {
                                Toast.makeText(HotelAndRestHouseActivity.this, "House added successfully!", Toast.LENGTH_SHORT).show();
                                dialog.dismiss();
                            })
                            .addOnFailureListener(e -> Toast.makeText(HotelAndRestHouseActivity.this, "Failed to add house.", Toast.LENGTH_SHORT).show());
                })
        ).addOnFailureListener(e -> Toast.makeText(HotelAndRestHouseActivity.this, "Image upload failed.", Toast.LENGTH_SHORT).show());
    }
}

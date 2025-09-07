package com.itstore.kachuaconnect.Activitys;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.itstore.kachuaconnect.Adapters.HospitalAdapter;
import com.itstore.kachuaconnect.ModelClasses.HospitalModel;
import com.itstore.kachuaconnect.R;

import java.util.List;
import java.util.UUID;

public class HospitalsActivity extends AppCompatActivity {

    FloatingActionButton addHospital_floatingActionButton;
    RecyclerView hospitals_RecyclerView;
    ImageView back_btn, search_btn;
    FirebaseFirestore db;
    FirebaseStorage storage;
    CollectionReference hospitalDetailsRef;

    Uri selectedImageUri;
    HospitalAdapter hospitalAdapter; // Define an adapter for RecyclerView

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospitals);

        addHospital_floatingActionButton = findViewById(R.id.addHospital_floatingActionButton);
        hospitals_RecyclerView = findViewById(R.id.hospitalList_recyclerView);
        back_btn = findViewById(R.id.back_btn); // Initialize back button
        search_btn = findViewById(R.id.search_btn); // Initialize search button

        back_btn.setOnClickListener(v -> finish());
        search_btn.setOnClickListener(v -> startActivity(new Intent(HospitalsActivity.this, SearchActivity.class)));

        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();
        hospitalDetailsRef = db.collection("HospitalHealthcare")
                .document("Hospitals")
                .collection("HospitalDetails");

        hospitals_RecyclerView.setLayoutManager(new LinearLayoutManager(this));

        addHospital_floatingActionButton.setOnClickListener(v -> openAddHospitalDialog());

        loadHospitals();
    }

    private void openAddHospitalDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_hospital, null);
        builder.setView(dialogView);

        EditText hospitalName = dialogView.findViewById(R.id.editTextHospitalName);
        EditText hospitalAddress = dialogView.findViewById(R.id.editTextHospitalAddress);
        EditText hospitalContactNumber = dialogView.findViewById(R.id.editTextHospitalContactNumber);
        EditText aboutHospital = dialogView.findViewById(R.id.editTextAboutHospital);
        ImageView hospitalImage = dialogView.findViewById(R.id.imageViewHospital);
        Button btnAddHospital = dialogView.findViewById(R.id.btnAddHospital);

        hospitalImage.setOnClickListener(v -> requestImagePermission());

        AlertDialog dialog = builder.create();
        btnAddHospital.setOnClickListener(v -> {
            String name = hospitalName.getText().toString().trim();
            String address = hospitalAddress.getText().toString().trim();
            String contactNumber = hospitalContactNumber.getText().toString().trim();
            String about = aboutHospital.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(address) || TextUtils.isEmpty(contactNumber) || TextUtils.isEmpty(about) || selectedImageUri == null) {
                Toast.makeText(this, "All fields and image are required", Toast.LENGTH_SHORT).show();
                return;
            }

            uploadHospitalData(name, address,contactNumber, about);
            dialog.dismiss();
        });

        dialog.show();
    }

    private void requestImagePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, 101);
            } else {
                selectImageFromGallery();
            }
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 102);
            } else {
                selectImageFromGallery();
            }
        } else {
            // For older devices, permissions are granted during installation
            selectImageFromGallery();
        }
    }

    private void selectImageFromGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        imagePickerLauncher.launch(intent);
    }

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    // Display the selected image in the ImageView
                    ImageView hospitalImage = findViewById(R.id.imageViewHospital);
                    hospitalImage.setImageURI(selectedImageUri);
                }
            });

    private void uploadHospitalData(String name, String address, String contactNumber, String about) {
        if (selectedImageUri == null) return;

        StorageReference storageRef = storage.getReference("HospitalImages/").child(UUID.randomUUID().toString());
        storageRef.putFile(selectedImageUri)
                .addOnSuccessListener(taskSnapshot -> storageRef.getDownloadUrl()
                        .addOnSuccessListener(uri -> {
                            HospitalModel hospital = new HospitalModel(name, address, contactNumber, about, uri.toString());

                            hospitalDetailsRef.add(hospital)
                                    .addOnSuccessListener(documentReference -> {
                                        Toast.makeText(this, "Hospital added successfully", Toast.LENGTH_SHORT).show();
                                        loadHospitals();
                                    })
                                    .addOnFailureListener(e -> Toast.makeText(this, "Failed to add hospital", Toast.LENGTH_SHORT).show());
                        }))
                .addOnFailureListener(e -> Toast.makeText(this, "Image upload failed", Toast.LENGTH_SHORT).show());
    }

    private void loadHospitals() {
        hospitalDetailsRef.get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<HospitalModel> hospitals = queryDocumentSnapshots.toObjects(HospitalModel.class);
                    hospitalAdapter = new HospitalAdapter(hospitals);
                    hospitals_RecyclerView.setAdapter(hospitalAdapter);
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to load hospitals", Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101 || requestCode == 102) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                selectImageFromGallery();
            } else {
                Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}


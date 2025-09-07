package com.itstore.kachuaconnect.Activitys;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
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

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.itstore.kachuaconnect.Adapters.NurseAdapter;
import com.itstore.kachuaconnect.ModelClasses.NurseModel;
import com.itstore.kachuaconnect.R;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NurseActivity extends AppCompatActivity {

    RecyclerView nurseList_recyclerView;
    FloatingActionButton nurse_floatingActionButton;
    ImageView back_btn, search_btn;
    private static final int REQUEST_IMAGE_PERMISSION = 100;
    private static final int PICK_IMAGE_REQUEST = 101;
    private Uri nurseImageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nurse);

        nurseList_recyclerView = findViewById(R.id.nurseList_recyclerView);
        nurse_floatingActionButton = findViewById(R.id.nurse_floatingActionButton);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        search_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NurseActivity.this, SearchActivity.class);
                startActivity(intent);
            }
        });

        nurse_floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddNurseDialog();
            }
        });


        showNurseList();



    }//-----

    private void showNurseList() {
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();
        CollectionReference nurseRef = firestore.collection("HospitalHealthcare").document("Nurse").collection("NurseDetails");

        // Fetch data from Firestore
        nurseRef.get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                List<NurseModel> nurseList = new ArrayList<>();
                for (QueryDocumentSnapshot document : task.getResult()) {
                    // Map document data to NurseModel
                    NurseModel nurse = document.toObject(NurseModel.class);
                    nurseList.add(nurse);
                }

                // Set up RecyclerView with NurseAdapter
                NurseAdapter nurseAdapter = new NurseAdapter(this, nurseList);
                nurseList_recyclerView.setAdapter(nurseAdapter);
                nurseList_recyclerView.setLayoutManager(new LinearLayoutManager(this));
            } else {
                Toast.makeText(this, "Failed to load nurse list: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }


    private void showAddNurseDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_nurse, null);
        builder.setView(dialogView);

        ImageView nurseImageView = dialogView.findViewById(R.id.nurseImageView);
        EditText nurseNameEditText = dialogView.findViewById(R.id.nurseNameEditText);
        EditText nurseWorkplaceEditText = dialogView.findViewById(R.id.nurseWorkplaceEditText);
        EditText nurseContactNumberEditText = dialogView.findViewById(R.id.nurseContactNumberEditText);
        EditText nurseAddressEditText = dialogView.findViewById(R.id.nurseAddressEditText);
        EditText nurseAboutEditText = dialogView.findViewById(R.id.nurseAboutEditText);
        Button saveButton = dialogView.findViewById(R.id.saveNurseButton);
        //Button cancelButton = dialogView.findViewById(R.id.cancel_button);

        nurseImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkPermissionsAndPickImage();
            }
        });

        AlertDialog dialog = builder.create();

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nurseNameEditText.getText().toString().trim();
                String workplace = nurseWorkplaceEditText.getText().toString().trim();
                String contactNumber = nurseContactNumberEditText.getText().toString().trim();
                String address = nurseAddressEditText.getText().toString().trim();
                String about = nurseAboutEditText.getText().toString().trim();

                if (TextUtils.isEmpty(name) || TextUtils.isEmpty(workplace) || TextUtils.isEmpty(address) || nurseImageUri == null) {
                    Toast.makeText(NurseActivity.this, "All fields are required!", Toast.LENGTH_SHORT).show();
                    return;
                }

                saveNurseDetailsToFirestore(name, workplace, contactNumber, address, about, nurseImageUri);
                dialog.dismiss();
            }
        });



        dialog.show();
    }

    private void saveNurseDetailsToFirestore(String name, String workplace, String contactNumber, String address, String about, Uri imageUri) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        Map<String, Object> nurseDetails = new HashMap<>();
        nurseDetails.put("nurseName", name);
        nurseDetails.put("workplace", workplace);
        nurseDetails.put("contactNumber", contactNumber);
        nurseDetails.put("address", address);
        nurseDetails.put("about", about);
        nurseDetails.put("imageUrl", imageUri.toString());

        db.collection("HospitalHealthcare").document("Nurse").collection("NurseDetails")
                .add(nurseDetails)
                .addOnSuccessListener(documentReference -> Toast.makeText(NurseActivity.this, "Nurse added successfully!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(NurseActivity.this, "Failed to add nurse: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void checkPermissionsAndPickImage() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_IMAGE_PERMISSION);
            } else {
                pickImageFromGallery();
            }
        } else { // Android 12 এবং তার আগের সংস্করণ
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_IMAGE_PERMISSION);
            } else {
                pickImageFromGallery();
            }
        }
    }

    private void pickImageFromGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_IMAGE_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                pickImageFromGallery();
            } else {
                Toast.makeText(this, "Permission Denied!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            nurseImageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), nurseImageUri);
                // Set image to ImageView in dialog
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}

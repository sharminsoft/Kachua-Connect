package com.itstore.kachuaconnect.Activitys;

import android.Manifest;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.itstore.kachuaconnect.Adapters.LawyerAdapter;
import com.itstore.kachuaconnect.ModelClasses.LawyerModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LawyerActivity extends AppCompatActivity {

    FloatingActionButton addLawyer_floatingActionButton;
    ImageView back_btn, search_btn;
    RecyclerView lawyerList_recyclerView;
    private Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lawyer);

        addLawyer_floatingActionButton = findViewById(R.id.addLawyer_floatingActionButton);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);
        lawyerList_recyclerView = findViewById(R.id.lawyerList_recyclerView);

        back_btn.setOnClickListener(v -> finish());

        search_btn.setOnClickListener(v -> {
            Intent intent = new Intent(LawyerActivity.this, SearchActivity.class);
            startActivity(intent);
        });

        addLawyer_floatingActionButton.setOnClickListener(v -> showAddLawyerDialog());
        
        lawyerList_recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadLawyerData();
    }

    private void loadLawyerData() {
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();

        firestore.collection("LawAndRegister")
                .document("Lawyer")
                .collection("LawyerDetails")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<LawyerModel> lawyerList = new ArrayList<>();

                    for (DocumentSnapshot snapshot : queryDocumentSnapshots) {
                        LawyerModel lawyer = snapshot.toObject(LawyerModel.class);
                        lawyerList.add(lawyer);
                    }

                    LawyerAdapter adapter = new LawyerAdapter(this, lawyerList);
                    lawyerList_recyclerView.setAdapter(adapter);
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to load data: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }


    private void showAddLawyerDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(getLayoutInflater().inflate(R.layout.dialog_add_lawyer, null));

        AlertDialog dialog = builder.create();
        dialog.show();

        ImageView lawyerImageView = dialog.findViewById(R.id.lawyer_image);
        lawyerImageView.setOnClickListener(v -> pickImage());

        dialog.findViewById(R.id.add_lawyer_btn).setOnClickListener(v -> {
            String name = ((android.widget.EditText) dialog.findViewById(R.id.lawyer_name)).getText().toString();
            String workplace = ((android.widget.EditText) dialog.findViewById(R.id.lawyer_workplace)).getText().toString();
            String address = ((android.widget.EditText) dialog.findViewById(R.id.lawyer_address)).getText().toString();
            String phone = ((android.widget.EditText) dialog.findViewById(R.id.lawyer_phone)).getText().toString();
            String description = ((android.widget.EditText) dialog.findViewById(R.id.lawyer_description)).getText().toString();

            if (imageUri != null && !name.isEmpty() && !workplace.isEmpty() && !address.isEmpty() && !phone.isEmpty() && !description.isEmpty()) {
                uploadImageAndSaveData(name, workplace, address, phone, description, dialog);
            } else {
                Toast.makeText(this, "Please fill all fields and select an image", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.findViewById(R.id.cancel_btn).setOnClickListener(v -> dialog.dismiss());
    }

    private void pickImage() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, 100);
        } else {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 100);
        }

        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        pickImageLauncher.launch(intent);
    }

    private final ActivityResultLauncher<Intent> pickImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    imageUri = result.getData().getData();
                    ImageView lawyerImageView = findViewById(R.id.lawyer_image);
                    lawyerImageView.setImageURI(imageUri);
                }
            });

    private void uploadImageAndSaveData(String name, String workplace, String address, String phone, String description, AlertDialog dialog) {
        StorageReference storageReference = FirebaseStorage.getInstance().getReference("LawyerImages/" + System.currentTimeMillis() + ".jpg");

        storageReference.putFile(imageUri).addOnSuccessListener(taskSnapshot ->
                storageReference.getDownloadUrl().addOnSuccessListener(uri -> {
                    saveLawyerData(name, workplace, address, phone, description, uri.toString(), dialog);
                })
        ).addOnFailureListener(e -> Toast.makeText(this, "Image upload failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void saveLawyerData(String name, String workplace, String address, String phone, String description, String imageUrl, AlertDialog dialog) {
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();

        Map<String, Object> lawyerData = new HashMap<>();
        lawyerData.put("name", name);
        lawyerData.put("workplace", workplace);
        lawyerData.put("address", address);
        lawyerData.put("phone", phone);
        lawyerData.put("description", description);
        lawyerData.put("imageUrl", imageUrl);

        firestore.collection("LawAndRegister")
                .document("Lawyer")
                .collection("LawyerDetails")
                .add(lawyerData)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Lawyer added successfully", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to add lawyer: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}

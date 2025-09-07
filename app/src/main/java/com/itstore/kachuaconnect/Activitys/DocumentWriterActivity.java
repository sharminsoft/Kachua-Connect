package com.itstore.kachuaconnect.Activitys;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.itstore.kachuaconnect.Adapters.DocumentWriterAdapter;
import com.itstore.kachuaconnect.ModelClasses.DocumentWriterModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class DocumentWriterActivity extends AppCompatActivity {

    FloatingActionButton addWriter_floatingActionButton;
    ImageView back_btn, search_btn;
    RecyclerView writerList_recyclerView;
    private Uri selectedImageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_document_writer);

        addWriter_floatingActionButton = findViewById(R.id.addWriter_floatingActionButton);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);
        writerList_recyclerView = findViewById(R.id.writerList_recyclerView);

        back_btn.setOnClickListener(v -> finish());

        search_btn.setOnClickListener(v -> {
            Intent intent = new Intent(DocumentWriterActivity.this, SearchActivity.class);
            startActivity(intent);
        });

        addWriter_floatingActionButton.setOnClickListener(v -> showAddWriterDialog());

        writerList_recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadWriterList();

    }

    private void loadWriterList() {
        // Firestore instance
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();

        // Create a list to store writer data
        List<DocumentWriterModel> writerList = new ArrayList<>();

        // Reference to the Firestore collection
        CollectionReference writerCollection = firestore
                .collection("LawAndRegister")
                .document("DocumentWriter")
                .collection("DocumentWriterDetails");

        // Fetch data from Firestore
        writerCollection.get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        // Clear the list to avoid duplication
                        writerList.clear();

                        // Iterate through Firestore documents
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            DocumentWriterModel writer = document.toObject(DocumentWriterModel.class);
                            writerList.add(writer);
                        }

                        // Bind data to RecyclerView
                        DocumentWriterAdapter adapter = new DocumentWriterAdapter(writerList);
                        writerList_recyclerView.setAdapter(adapter);

                    } else {
                        Toast.makeText(this, "Failed to load writer list.", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }


    private void showAddWriterDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_writer, null);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        EditText nameInput = dialogView.findViewById(R.id.writer_name_input);
        EditText addressInput = dialogView.findViewById(R.id.writer_address_input);
        EditText phoneInput = dialogView.findViewById(R.id.writer_phone_input);
        EditText descriptionInput = dialogView.findViewById(R.id.writer_description_input);
        ImageView imagePicker = dialogView.findViewById(R.id.writer_image_picker);
        Button saveButton = dialogView.findViewById(R.id.save_button);

        imagePicker.setOnClickListener(v -> pickImage());

        AlertDialog dialog = builder.create();

        saveButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String address = addressInput.getText().toString().trim();
            String phone = phoneInput.getText().toString().trim();
            String description = descriptionInput.getText().toString().trim();

            if (name.isEmpty() || address.isEmpty() || phone.isEmpty() || description.isEmpty() || selectedImageUri == null) {
                Toast.makeText(this, "Please fill all fields and select an image!", Toast.LENGTH_SHORT).show();
                return;
            }

            uploadDataToFirestore(name, address, phone, description, selectedImageUri);
            dialog.dismiss();
        });

        dialog.show();
    }

    private void pickImage() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.READ_MEDIA_IMAGES}, 1001);
                return;
            }
        } else {
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1002);
                return;
            }
        }

        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        pickImageLauncher.launch(intent);
    }

    private final ActivityResultLauncher<Intent> pickImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    ImageView imagePicker = findViewById(R.id.writer_image_picker);
                    imagePicker.setImageURI(selectedImageUri);
                }
            });

    private void uploadDataToFirestore(String name, String address, String phone, String description, Uri imageUri) {
        FirebaseStorage storage = FirebaseStorage.getInstance();
        StorageReference storageRef = storage.getReference().child("DocumentWriterImages/" + UUID.randomUUID().toString());

        storageRef.putFile(imageUri).addOnSuccessListener(taskSnapshot ->
                        storageRef.getDownloadUrl().addOnSuccessListener(uri -> {
                            Map<String, Object> writerData = new HashMap<>();
                            writerData.put("name", name);
                            writerData.put("address", address);
                            writerData.put("phone", phone);
                            writerData.put("description", description);
                            writerData.put("imageUrl", uri.toString());

                            FirebaseFirestore firestore = FirebaseFirestore.getInstance();
                            firestore.collection("LawAndRegister")
                                    .document("DocumentWriter")
                                    .collection("DocumentWriterDetails")
                                    .add(writerData)
                                    .addOnSuccessListener(aVoid ->
                                            Toast.makeText(this, "Writer added successfully!", Toast.LENGTH_SHORT).show())
                                    .addOnFailureListener(e ->
                                            Toast.makeText(this, "Failed to add writer: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                        }))
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Failed to upload image: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}

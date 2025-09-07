package com.itstore.kachuaconnect.Activitys;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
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
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.itstore.kachuaconnect.Adapters.MediaAdapter;
import com.itstore.kachuaconnect.ModelClasses.MediaModel;
import com.itstore.kachuaconnect.R;
import com.itstore.kachuaconnect.Utils.ImageUploadHelper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OnlineMediaActivity extends AppCompatActivity {

    // UI Elements
    private FloatingActionButton addOnlineMediaButton;
    private ImageView backButton, searchButton;
    private RecyclerView onlineMediaRecyclerView;

    // Firebase and Utils
    private FirebaseFirestore db;
    private ImageUploadHelper imageUploadHelper;
    private Uri selectedImageUri;

    // Dialog-related fields
    private AlertDialog currentDialog;
    private ImageView dialogImageView;

    // Image Picker Result Launcher
    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    if (dialogImageView != null) {
                        dialogImageView.setImageURI(selectedImageUri);
                    }
                }
            });

    // Permission Request Result Launcher
    private final ActivityResultLauncher<String> permissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    imageUploadHelper.openImagePicker();
                } else {
                    Toast.makeText(this, "Permission required to proceed.", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_online_media);

        initializeViews();
        setupHelpers();
        setupClickListeners();
        loadMediaData();
    }

    private void initializeViews() {
        addOnlineMediaButton = findViewById(R.id.addOnlineMedia_floatingActionButton);
        backButton = findViewById(R.id.back_btn);
        searchButton = findViewById(R.id.search_btn);
        onlineMediaRecyclerView = findViewById(R.id.onlineMediaList_recyclerView);
    }

    private void setupHelpers() {
        db = FirebaseFirestore.getInstance();
        imageUploadHelper = new ImageUploadHelper(this, imagePickerLauncher, permissionLauncher);
        imageUploadHelper.setCallback(new ImageUploadHelper.ImageUploadCallback() {
            @Override
            public void onImageUploaded(String imageUrl) {
                saveMediaData(imageUrl);
            }

            @Override
            public void onError(String message) {
                Toast.makeText(OnlineMediaActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupClickListeners() {
        addOnlineMediaButton.setOnClickListener(v -> showAddMediaDialog());
        backButton.setOnClickListener(v -> finish());
    }

    private void loadMediaData() {
        onlineMediaRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        db.collection("MediaAndNewspapers")
                .document("Online Media")
                .collection("OnlineMediaDetails")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<MediaModel> mediaList = new ArrayList<>();
                    for (DocumentSnapshot document : queryDocumentSnapshots) {
                        MediaModel media = document.toObject(MediaModel.class);
                        if (media != null) {
                            mediaList.add(media);
                        }
                    }

                    MediaAdapter mediaAdapter = new MediaAdapter(mediaList);
                    onlineMediaRecyclerView.setAdapter(mediaAdapter);
                })
                .addOnFailureListener(e -> Toast.makeText(
                        this, "Failed to load data: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void showAddMediaDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_media, null);

        dialogImageView = dialogView.findViewById(R.id.mediaImage);
        EditText nameInput = dialogView.findViewById(R.id.nameInput);
        EditText channelInput = dialogView.findViewById(R.id.channelInput);
        EditText phoneInput = dialogView.findViewById(R.id.phoneInput);

        dialogImageView.setOnClickListener(v -> imageUploadHelper.checkAndRequestPermission());

        builder.setView(dialogView)
                .setTitle("Add Online Media")
                .setPositiveButton("Save", (dialog, which) -> {
                    if (selectedImageUri != null) {
                        imageUploadHelper.uploadImage(selectedImageUri, "media_images");
                    } else {
                        Toast.makeText(this, "Please select an image.", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null);

        currentDialog = builder.create();
        currentDialog.show();
    }

    private void saveMediaData(String imageUrl) {
        if (currentDialog == null) return;

        View dialogView = currentDialog.getWindow().getDecorView();
        EditText nameInput = dialogView.findViewById(R.id.nameInput);
        EditText channelInput = dialogView.findViewById(R.id.channelInput);
        EditText phoneInput = dialogView.findViewById(R.id.phoneInput);

        String name = nameInput.getText().toString();
        String channel = channelInput.getText().toString();
        String phone = phoneInput.getText().toString();

        if (name.isEmpty() || channel.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Please fill in all the fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> mediaData = new HashMap<>();
        mediaData.put("name", name);
        mediaData.put("about", channel);
        mediaData.put("phone", phone);
        mediaData.put("imageUrl", imageUrl);

        db.collection("MediaAndNewspapers")
                .document("Online Media")
                .collection("OnlineMediaDetails")
                .add(mediaData)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Media added successfully.", Toast.LENGTH_SHORT).show();
                    selectedImageUri = null;
                    currentDialog.dismiss();
                })
                .addOnFailureListener(e -> Toast.makeText(
                        this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        imageUploadHelper.handlePermissionResult(requestCode, permissions, grantResults);
    }
}

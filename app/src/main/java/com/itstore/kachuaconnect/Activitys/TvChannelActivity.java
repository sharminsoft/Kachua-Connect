package com.itstore.kachuaconnect.Activitys;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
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

public class TvChannelActivity extends AppCompatActivity {

    private FloatingActionButton addTvChannel_floatingActionButton;
    private RecyclerView tvChannelList_recyclerView;
    private ImageView back_btn, search_btn, channelImage;
    private FirebaseFirestore db;
    private AlertDialog dialog;
    private ImageUploadHelper imageHelper;
    private Uri selectedImageUri;

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    channelImage.setImageURI(selectedImageUri);
                }
            }
    );

    private final ActivityResultLauncher<String> permissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    imageHelper.openImagePicker();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tv_channel);

        initializeViews();
        initializeFirebase();
        setupImageHelper();
        setupClickListeners();
        loadMediaData();
    }

    private void loadMediaData() {


        db.collection("MediaAndNewspapers")
                .document("TVChannel")
                .collection("TVChannelDetails")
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
                    tvChannelList_recyclerView.setAdapter(mediaAdapter);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "ডাটা লোড করতে ব্যর্থ: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void initializeViews() {
        addTvChannel_floatingActionButton = findViewById(R.id.addTvChannel_floatingActionButton);
        tvChannelList_recyclerView = findViewById(R.id.tvChannelList_recyclerView);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);

        tvChannelList_recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void initializeFirebase() {
        db = FirebaseFirestore.getInstance();
    }

    private void setupImageHelper() {
        imageHelper = new ImageUploadHelper(this, imagePickerLauncher, permissionLauncher);
        imageHelper.setCallback(new ImageUploadHelper.ImageUploadCallback() {
            @Override
            public void onImageUploaded(String imageUrl) {
                saveChannelData(imageUrl);
            }

            @Override
            public void onError(String message) {
                Toast.makeText(TvChannelActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupClickListeners() {
        back_btn.setOnClickListener(v -> finish());
        addTvChannel_floatingActionButton.setOnClickListener(v -> showAddChannelDialog());
    }

    private void showAddChannelDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_tv_channel, null);
        builder.setView(dialogView);

        channelImage = dialogView.findViewById(R.id.channelImage);
        EditText nameEdit = dialogView.findViewById(R.id.channelNameEdit);
        EditText aboutEdit = dialogView.findViewById(R.id.channelAboutEdit);
        EditText phoneEdit = dialogView.findViewById(R.id.channelPhoneEdit);
        Button submitBtn = dialogView.findViewById(R.id.channelSubmitBtn);

        channelImage.setOnClickListener(v -> imageHelper.checkAndRequestPermission());
        submitBtn.setOnClickListener(v -> {
            if (validateInputs(nameEdit, phoneEdit)) {
                imageHelper.uploadImage(selectedImageUri, "tv_channels");
            }
        });

        dialog = builder.create();
        dialog.show();
    }

    private boolean validateInputs(EditText... editTexts) {
        for (EditText editText : editTexts) {
            if (editText.getText().toString().trim().isEmpty()) {
                editText.setError("This field is required");
                return false;
            }
        }
        if (selectedImageUri == null) {
            Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void saveChannelData(String imageUrl) {
        EditText nameEdit = dialog.findViewById(R.id.channelNameEdit);
        EditText aboutEdit = dialog.findViewById(R.id.channelAboutEdit);
        EditText phoneEdit = dialog.findViewById(R.id.channelPhoneEdit);

        Map<String, Object> channel = new HashMap<>();
        channel.put("name", nameEdit.getText().toString());
        channel.put("about", aboutEdit.getText().toString());
        channel.put("phone", phoneEdit.getText().toString());
        channel.put("imageUrl", imageUrl);
        channel.put("timestamp", System.currentTimeMillis());

        db.collection("MediaAndNewspapers")
                .document("TVChannel")
                .collection("TVChannelDetails")
                .add(channel)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "TV Channel added successfully", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to add TV Channel", Toast.LENGTH_SHORT).show();
                });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        imageHelper.handlePermissionResult(requestCode, permissions, grantResults);
    }
}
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
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.FirebaseFirestore;
import com.itstore.kachuaconnect.Utils.ImageUploadHelper;
import com.itstore.kachuaconnect.R;


import java.util.HashMap;
import java.util.Map;

public class JournalistActivity extends AppCompatActivity {

    private ImageView back_btn, search_btn, journalistImage;
    private FloatingActionButton addJournalist_floatingActionButton;
    private RecyclerView journalistList_recyclerView;
    private Uri selectedImageUri;
    private FirebaseFirestore db;
    private AlertDialog dialog;
    private ImageUploadHelper imageHelper;

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    journalistImage.setImageURI(selectedImageUri);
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
        setContentView(R.layout.activity_journalist);

        initializeViews();
        initializeFirebase();
        setupImageHelper();
        setupClickListeners();
    }

    private void initializeViews() {
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);
        addJournalist_floatingActionButton = findViewById(R.id.addJournalist_floatingActionButton);
        journalistList_recyclerView = findViewById(R.id.journalistList_recyclerView);
    }

    private void initializeFirebase() {
        db = FirebaseFirestore.getInstance();
    }

    private void setupImageHelper() {
        imageHelper = new ImageUploadHelper(this, imagePickerLauncher, permissionLauncher);
        imageHelper.setCallback(new ImageUploadHelper.ImageUploadCallback() {
            @Override
            public void onImageUploaded(String imageUrl) {
                saveJournalistData(imageUrl);
            }

            @Override
            public void onError(String message) {
                Toast.makeText(JournalistActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupClickListeners() {
        back_btn.setOnClickListener(v -> finish());
        search_btn.setOnClickListener(v -> startActivity(new Intent(this, SearchActivity.class)));
        addJournalist_floatingActionButton.setOnClickListener(v -> showAddJournalistDialog());
    }

    private void showAddJournalistDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_journalist, null);
        builder.setView(dialogView);

        journalistImage = dialogView.findViewById(R.id.journalistImage);
        EditText nameEdit = dialogView.findViewById(R.id.nameEdit);
        EditText designationEdit = dialogView.findViewById(R.id.designationEdit);
        EditText organizationEdit = dialogView.findViewById(R.id.organizationEdit);
        EditText aboutEdit = dialogView.findViewById(R.id.aboutEdit);
        EditText phoneEdit = dialogView.findViewById(R.id.phoneEdit);
        Button submitBtn = dialogView.findViewById(R.id.submitBtn);

        journalistImage.setOnClickListener(v -> imageHelper.checkAndRequestPermission());
        submitBtn.setOnClickListener(v -> {
            if (validateInputs(nameEdit, designationEdit, organizationEdit, phoneEdit)) {
                imageHelper.uploadImage(selectedImageUri, "journalists");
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

    private void saveJournalistData(String imageUrl) {
        Map<String, Object> journalist = new HashMap<>();
        // Get dialog view references
        EditText nameEdit = dialog.findViewById(R.id.nameEdit);
        EditText designationEdit = dialog.findViewById(R.id.designationEdit);
        EditText organizationEdit = dialog.findViewById(R.id.organizationEdit);
        EditText aboutEdit = dialog.findViewById(R.id.aboutEdit);
        EditText phoneEdit = dialog.findViewById(R.id.phoneEdit);

        journalist.put("name", nameEdit.getText().toString());
        journalist.put("designation", designationEdit.getText().toString());
        journalist.put("organization", organizationEdit.getText().toString());
        journalist.put("about", aboutEdit.getText().toString());
        journalist.put("phone", phoneEdit.getText().toString());
        journalist.put("imageUrl", imageUrl);
        journalist.put("timestamp", System.currentTimeMillis());

        db.collection("MediaAndNewspapers")
                .document("Journalist")
                .collection("JournalistDetails")
                .add(journalist)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Journalist added successfully", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to add journalist", Toast.LENGTH_SHORT).show();
                });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        imageHelper.handlePermissionResult(requestCode, permissions, grantResults);
    }
}
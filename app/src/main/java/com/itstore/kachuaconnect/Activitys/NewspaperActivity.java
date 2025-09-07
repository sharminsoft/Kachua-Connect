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

public class NewspaperActivity extends AppCompatActivity {

    private FloatingActionButton addNewspaper_floatingActionButton;
    private RecyclerView newspaperList_recyclerView;
    private ImageView back_btn, search_btn, newspaperImage;
    private FirebaseFirestore db;
    private AlertDialog dialog;
    private ImageUploadHelper imageHelper;
    private Uri selectedImageUri;

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    newspaperImage.setImageURI(selectedImageUri);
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
        setContentView(R.layout.activity_newspaper);

        initializeViews();
        initializeFirebase();
        setupImageHelper();
        setupClickListeners();
        loadMediaData();
    }


    private void loadMediaData() {


        db.collection("MediaAndNewspapers")
                .document("Newspaper")
                .collection("NewspaperDetails")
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
                    newspaperList_recyclerView.setAdapter(mediaAdapter);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "ডাটা লোড করতে ব্যর্থ: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void initializeViews() {
        addNewspaper_floatingActionButton = findViewById(R.id.addNewspaper_floatingActionButton);
        newspaperList_recyclerView = findViewById(R.id.newspaperList_recyclerView);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);
        newspaperList_recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void initializeFirebase() {
        db = FirebaseFirestore.getInstance();
    }

    private void setupImageHelper() {
        imageHelper = new ImageUploadHelper(this, imagePickerLauncher, permissionLauncher);
        imageHelper.setCallback(new ImageUploadHelper.ImageUploadCallback() {
            @Override
            public void onImageUploaded(String imageUrl) {
                saveNewspaperData(imageUrl);
            }

            @Override
            public void onError(String message) {
                Toast.makeText(NewspaperActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupClickListeners() {
        back_btn.setOnClickListener(v -> finish());
        search_btn.setOnClickListener(v -> startActivity(new Intent(this, SearchActivity.class)));
        addNewspaper_floatingActionButton.setOnClickListener(v -> showAddNewspaperDialog());
    }

    private void showAddNewspaperDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_newspaper, null);
        builder.setView(dialogView);

        newspaperImage = dialogView.findViewById(R.id.newspaperImage);
        EditText nameEdit = dialogView.findViewById(R.id.nameEdit);
        EditText aboutEdit = dialogView.findViewById(R.id.aboutEdit);
        EditText phoneEdit = dialogView.findViewById(R.id.phoneEdit);
        Button submitBtn = dialogView.findViewById(R.id.submitBtn);

        newspaperImage.setOnClickListener(v -> imageHelper.checkAndRequestPermission());
        submitBtn.setOnClickListener(v -> {
            if (validateInputs(nameEdit, phoneEdit)) {
                imageHelper.uploadImage(selectedImageUri, "newspapers");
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

    private void saveNewspaperData(String imageUrl) {
        EditText nameEdit = dialog.findViewById(R.id.nameEdit);
        EditText aboutEdit = dialog.findViewById(R.id.aboutEdit);
        EditText phoneEdit = dialog.findViewById(R.id.phoneEdit);

        Map<String, Object> newspaper = new HashMap<>();
        newspaper.put("name", nameEdit.getText().toString());
        newspaper.put("about", aboutEdit.getText().toString());
        newspaper.put("phone", phoneEdit.getText().toString());
        newspaper.put("imageUrl", imageUrl);
        newspaper.put("timestamp", System.currentTimeMillis());

        db.collection("MediaAndNewspapers")
                .document("Newspaper")
                .collection("NewspaperDetails")
                .add(newspaper)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Newspaper added successfully", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to add newspaper", Toast.LENGTH_SHORT).show();
                });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        imageHelper.handlePermissionResult(requestCode, permissions, grantResults);
    }
}
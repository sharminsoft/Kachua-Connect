package com.itstore.kachuaconnect.Activitys;

import android.Manifest;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.itstore.kachuaconnect.Adapters.WorkerAdapter;
import com.itstore.kachuaconnect.ModelClasses.WorkerModel;
import com.itstore.kachuaconnect.R;
import com.itstore.kachuaconnect.Utils.ImageUploadHelper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OccupationActivity extends AppCompatActivity {

    private FloatingActionButton addWorker_floatingActionButton;
    private FirebaseFirestore firestore;
    private Uri selectedImageUri;
    private ImageUploadHelper imageUploadHelper;
    RecyclerView workerList_recyclerView;

    String itemName;
    TextView occupationName;
    ImageView back_btn, search_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_occupation);

        addWorker_floatingActionButton = findViewById(R.id.addWorker_floatingActionButton);
        workerList_recyclerView = findViewById(R.id.workerList_recyclerView);
        firestore = FirebaseFirestore.getInstance();

        itemName = getIntent().getStringExtra("itemName");
        occupationName = findViewById(R.id.occupationName);
        occupationName.setText(itemName);

        ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        selectedImageUri = result.getData().getData();
                        Toast.makeText(this, "Image selected", Toast.LENGTH_SHORT).show();
                    }
                });

        ActivityResultLauncher<String> permissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        imageUploadHelper.openImagePicker();
                    } else {
                        Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
                    }
                });

        imageUploadHelper = new ImageUploadHelper(this, imagePickerLauncher, permissionLauncher);

        addWorker_floatingActionButton.setOnClickListener(view -> showAddWorkerDialog());

        loadWorkerData();

        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);
        back_btn.setOnClickListener(v -> finish());
        search_btn.setOnClickListener(v -> {
            Intent intent = new Intent(OccupationActivity.this, SearchActivity.class);
            intent.putExtra("itemName", itemName);
            startActivity(intent);
        });

    }

    private void loadWorkerData() {
        firestore.collection("HousingRepairs")
                .document("Occupations Data")
                .collection("AllOccupation")
                .whereEqualTo("workerOccupation", itemName)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty()) {
                        List<WorkerModel> workerList = new ArrayList<>();
                        for (DocumentSnapshot snapshot : queryDocumentSnapshots.getDocuments()) {
                            WorkerModel worker = snapshot.toObject(WorkerModel.class);
                            workerList.add(worker);
                        }
                        // Pass the list to your RecyclerView adapter
                        WorkerAdapter adapter = new WorkerAdapter(workerList);
                        workerList_recyclerView.setAdapter(adapter);
                    } else {
                        Toast.makeText(this, "No workers found for " + itemName, Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error loading workers: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }


    private void showAddWorkerDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_worker, null);
        builder.setView(dialogView);

        ImageView selectImage = dialogView.findViewById(R.id.selectImage);
        EditText workerName = dialogView.findViewById(R.id.workerName);
        Spinner workerOccupation = dialogView.findViewById(R.id.workerOccupation);
        EditText workerAddress = dialogView.findViewById(R.id.workerAddress);
        EditText aboutWorker = dialogView.findViewById(R.id.aboutWorker);
        EditText contactWorker = dialogView.findViewById(R.id.contactNumberWorker);

        // Populate spinner with occupation options
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.occupation_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        workerOccupation.setAdapter(adapter);

        selectImage.setOnClickListener(v -> imageUploadHelper.checkAndRequestPermission());

        builder.setPositiveButton("Save", (dialog, which) -> {
            String name = workerName.getText().toString().trim();
            String occupation = workerOccupation.getSelectedItem().toString();
            String address = workerAddress.getText().toString().trim();
            String about = aboutWorker.getText().toString().trim();
            String contact = contactWorker.getText().toString().trim();

            if (TextUtils.isEmpty(name) || selectedImageUri == null) {
                Toast.makeText(this, "Please fill all fields and select an image", Toast.LENGTH_SHORT).show();
                return;
            }

            // Upload image and save data
            imageUploadHelper.setCallback(new ImageUploadHelper.ImageUploadCallback() {
                @Override
                public void onImageUploaded(String imageUrl) {
                    saveWorkerData(name, occupation, address, about, contact, imageUrl);
                }

                @Override
                public void onError(String message) {
                    Toast.makeText(OccupationActivity.this, "Error: " + message, Toast.LENGTH_SHORT).show();
                }
            });

            imageUploadHelper.uploadImage(selectedImageUri, "HousingRepairs/WorkerImages");
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void saveWorkerData(String name, String occupation, String address, String about,String contact, String imageUrl) {
        Map<String, Object> workerData = new HashMap<>();
        workerData.put("workerName", name);
        workerData.put("workerOccupation", occupation);
        workerData.put("workerAddress", address);
        workerData.put("aboutWorker", about);
        workerData.put("contactWorker", contact);
        workerData.put("workerImageUrl", imageUrl);

        firestore.collection("HousingRepairs")
                .document("Occupations Data")
                .collection("AllOccupation")
                .add(workerData)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Worker added successfully", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}

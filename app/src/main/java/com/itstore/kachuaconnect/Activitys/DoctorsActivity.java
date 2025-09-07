package com.itstore.kachuaconnect.Activitys;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.itstore.kachuaconnect.Adapters.DoctorAdapter;
import com.itstore.kachuaconnect.ModelClasses.DoctorModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DoctorsActivity extends AppCompatActivity {

    FloatingActionButton addDoctor_floatingActionButton;
    RecyclerView doctorList_recyclerView;
    FirebaseFirestore firestore;
    FirebaseStorage storage;
    Uri selectedImageUri;

    ImageView back_btn, search_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctors);

        addDoctor_floatingActionButton = findViewById(R.id.addDoctor_floatingActionButton);
        doctorList_recyclerView = findViewById(R.id.doctorList_recyclerView);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);

        firestore = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();

        addDoctor_floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddDoctorDialog();
            }
        });

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        search_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DoctorsActivity.this, SearchActivity.class);
                startActivity(intent);
            }
        });


        doctorList_recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fetchingDoctorList();


    }

    private void fetchingDoctorList() {
        ArrayList<DoctorModel> doctorList = new ArrayList<>();
        DoctorAdapter adapter = new DoctorAdapter(this, doctorList); // Create adapter instance
        doctorList_recyclerView.setAdapter(adapter);

        firestore.collection("HospitalHealthcare")
                .document("Doctors")
                .collection("DoctorsDetails")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty()) {
                        doctorList.clear();
                        for (com.google.firebase.firestore.QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                            DoctorModel doctor = documentSnapshot.toObject(DoctorModel.class);
                            doctorList.add(doctor); // Add each doctor to the list
                        }
                        adapter.notifyDataSetChanged(); // Notify adapter about data changes
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(DoctorsActivity.this, "ডেটা লোড করতে ব্যর্থ!", Toast.LENGTH_SHORT).show());
    }


    private void showAddDoctorDialog() {
        // Inflate custom layout for the dialog
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_doctor, null);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        EditText doctorNameEditText = dialogView.findViewById(R.id.doctorNameEditText);
        Spinner specialistSpinner = dialogView.findViewById(R.id.specialistSpinner);
        EditText workplaceEditText = dialogView.findViewById(R.id.workplaceEditText);
        EditText treatmentEditText = dialogView.findViewById(R.id.treatmentEditText);
        EditText contactNumberEditText = dialogView.findViewById(R.id.contactNumberEditText);
        EditText chamber1EditText = dialogView.findViewById(R.id.chamber1EditText);
        EditText chamber2EditText = dialogView.findViewById(R.id.chamber2EditText);
        EditText chamber3EditText = dialogView.findViewById(R.id.chamber3EditText);
        EditText chamber4EditText = dialogView.findViewById(R.id.chamber4EditText);
        EditText chamber5EditText = dialogView.findViewById(R.id.chamber5EditText);
        ImageView add_imageBtn = dialogView.findViewById(R.id.add_image);

        Button submitButton = dialogView.findViewById(R.id.submitButton);

        // Specialist categories for Spinner
        String[] specialistCategories = {
                "কোন রোগে বিশেষজ্ঞ", "ব্রেস্ট সার্জন", "হৃদরোগ সার্জারি বিশেষজ্ঞ", "হৃদরোগ বিশেষজ্ঞ",
                "এ্যজমা, যক্ষা ও বক্ষব্যাধী বিশেষজ্ঞ", "শিশু নিউরোলজি ও অটিজম বিশেষজ্ঞ",
                "নবজাতক ও শিশু বিশেষজ্ঞ", "শিশু সার্জন", "পায়ু রাস্তা ও মলদ্বার বিশেষজ্ঞ সার্জন",
                "ডায়াবেটিস বিশেষজ্ঞ", "ডায়াবেটিস, থাইরয়েড ও হরমোন রোগ বিশেষজ্ঞ",
                "নাক, কান ও গলা বিশেষজ্ঞ", "চক্ষু বিশেষজ্ঞ", "খাদ্য ও পুষ্টি বিশেষজ্ঞ",
                "গ্যাস্ট্রোএন্টারোলজি বিশেষজ্ঞ", "জেনারেল ও ল্যাপারোস্কোপিক সার্জারি বিশেষজ্ঞ",
                "জেনারেল ফিজিসিয়ান", "গাইনী ক্যান্সার বিশেষজ্ঞ",
                "প্রসূতি ও স্ত্রীরোগ এবং বন্ধ্যাত্ব বিশেষজ্ঞ", "রক্তরোগ বিশেষজ্ঞ-হেমাটোলজিস্ট",
                "হেপাটোলজিস্ট-লিভার বিশেষজ্ঞ", "মেডিসিন বিশেষজ্ঞ", "কিডনীরোগ বিশেষজ্ঞ",
                "নিউরো সার্জন", "স্নায়ু রোগ-নিউরোলজি বিশেষজ্ঞ", "ক্যান্সার বিশেষজ্ঞ",
                "মুখ ও দন্ত বিশেষজ্ঞ সার্জন", "অর্থোপেডিক ও ট্রমা সার্জন", "হাড় ভাঙা ও পঙ্গু রোগ বিশেষজ্ঞ",
                "ফিজিক্যাল মেডিসিন বিশেষজ্ঞ", "ফিজিওথেরাপিস্ট", "প্লাস্টিক ও কসমেটিক সার্জন",
                "মনোরোগ বিশেষজ্ঞ", "বাত ব্যাথা, প্যারালাইসিস ও স্পাইন রিহ্যাব বিশেষজ্ঞ",
                "চর্ম ও যৌন রোগ বিশেষজ্ঞ", "থোরাসিক সার্জন-বক্ষব্যাধি সার্জন",
                "মূত্রনালী, মূত্রথলি ও অণ্ডকোষ রোগ বিশেষজ্ঞ এবং সার্জন"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, specialistCategories);
        specialistSpinner.setAdapter(adapter);

        AlertDialog alertDialog = builder.create();
        alertDialog.show();

        add_imageBtn.setOnClickListener(v -> requestGalleryPermission());

        submitButton.setOnClickListener(v -> {
            String doctorName = doctorNameEditText.getText().toString().trim();
            String specialist = specialistSpinner.getSelectedItem().toString();
            String workplace = workplaceEditText.getText().toString().trim();
            String contactNumber = contactNumberEditText.getText().toString().trim();
            String treatment = treatmentEditText.getText().toString().trim();

            if (TextUtils.isEmpty(doctorName) || TextUtils.isEmpty(workplace) || TextUtils.isEmpty(treatment) || TextUtils.isEmpty(contactNumber) || selectedImageUri == null) {
                Toast.makeText(DoctorsActivity.this, "সব তথ্য পূরণ করুন", Toast.LENGTH_SHORT).show();
                return;
            }

            // Upload image to Firebase Storage
            StorageReference storageRef = storage.getReference().child("doctor_images/" + System.currentTimeMillis() + ".jpg");
            storageRef.putFile(selectedImageUri).addOnSuccessListener(taskSnapshot -> storageRef.getDownloadUrl().addOnSuccessListener(uri -> {
                String imageUrl = uri.toString();

                Map<String, Object> doctorDetails = new HashMap<>();
                doctorDetails.put("doctorName", doctorName);
                doctorDetails.put("specialist", specialist);
                doctorDetails.put("workplace", workplace);
                doctorDetails.put("contactNumber", contactNumber);
                doctorDetails.put("treatment", treatment);
                doctorDetails.put("image", imageUrl);

                ArrayList<String> chambers = new ArrayList<>();
                if (!TextUtils.isEmpty(chamber1EditText.getText().toString()))
                    chambers.add(chamber1EditText.getText().toString());
                if (!TextUtils.isEmpty(chamber2EditText.getText().toString()))
                    chambers.add(chamber2EditText.getText().toString());
                if (!TextUtils.isEmpty(chamber3EditText.getText().toString()))
                    chambers.add(chamber3EditText.getText().toString());
                if (!TextUtils.isEmpty(chamber4EditText.getText().toString()))
                    chambers.add(chamber4EditText.getText().toString());
                if (!TextUtils.isEmpty(chamber5EditText.getText().toString()))
                    chambers.add(chamber5EditText.getText().toString());

                doctorDetails.put("chambers", chambers);

                firestore.collection("HospitalHealthcare")
                        .document("Doctors")
                        .collection("DoctorsDetails")
                        .add(doctorDetails)
                        .addOnSuccessListener(documentReference -> {
                            Toast.makeText(DoctorsActivity.this, "ডেটা সেভ হয়েছে!", Toast.LENGTH_SHORT).show();
                            alertDialog.dismiss();
                        })
                        .addOnFailureListener(e -> Toast.makeText(DoctorsActivity.this, "ডেটা সেভ করতে ব্যর্থ!", Toast.LENGTH_SHORT).show());

            })).addOnFailureListener(e -> Toast.makeText(DoctorsActivity.this, "ইমেজ আপলোড ব্যর্থ হয়েছে!", Toast.LENGTH_SHORT).show());
        });
    }

    private void requestGalleryPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.READ_MEDIA_IMAGES);
            } else {
                openGallery();
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE);
            } else {
                openGallery();
            }
        }
    }

    private final ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
        if (isGranted) {
            openGallery();
        } else {
            Toast.makeText(DoctorsActivity.this, "পারমিশন ডিনাই করা হয়েছে!", Toast.LENGTH_SHORT).show();
        }
    });

    private final ActivityResultLauncher<Intent> pickImageLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
            selectedImageUri = result.getData().getData();
            Toast.makeText(this, "ইমেজ সিলেক্ট করা হয়েছে!", Toast.LENGTH_SHORT).show();
        }
    });

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        pickImageLauncher.launch(intent);
    }
}

package com.itstore.kachuaconnect.Activitys;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.itstore.kachuaconnect.Fragments.CourierFragment;
import com.itstore.kachuaconnect.Fragments.DeliveryManFragment;
import com.itstore.kachuaconnect.R;

import java.util.HashMap;
import java.util.Map;

public class CourierServiceActivity extends AppCompatActivity {

    FloatingActionButton addCourierAndDeleveryManFloatingActionButton;
    ImageView back_btn, search_btn;
    TabLayout tabLayout;
    FrameLayout courierFrameLayout;

    private Uri selectedImageUri;
    private final FirebaseFirestore firestore = FirebaseFirestore.getInstance();
    private final StorageReference storageReference = FirebaseStorage.getInstance().getReference("images/");

    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    Toast.makeText(this, "Image selected successfully", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courier_service);

        addCourierAndDeleveryManFloatingActionButton = findViewById(R.id.addCourierAndDeleveryManFloatingActionButton);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);
        tabLayout = findViewById(R.id.tab_layout);
        courierFrameLayout = findViewById(R.id.courierFrameLayout);

        addCourierAndDeleveryManFloatingActionButton.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(CourierServiceActivity.this);
            builder.setTitle("Add Option")
                    .setItems(new String[]{"Courier", "Delivery Man"}, (dialog, which) -> {
                        if (which == 0) {
                            showAddCourierDialog();
                        } else if (which == 1) {
                            showAddDeliveryManDialog();
                        }
                    })
                    .show();
        });


        back_btn.setOnClickListener(v -> finish());

        search_btn.setOnClickListener(v -> {
            Intent intent = new Intent(CourierServiceActivity.this, SearchActivity.class);
            startActivity(intent);
        });


        initializeTabs();
    }

    private void initializeTabs() {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.add(R.id.courierFrameLayout, new CourierFragment());
        fragmentTransaction.commit();

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int tabPosition = tab.getPosition();
                if (tabPosition == 0) {
                    replaceFragment(new CourierFragment());
                } else if (tabPosition == 1) {
                    replaceFragment(new DeliveryManFragment());
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.courierFrameLayout, fragment);
        fragmentTransaction.commit();
    }

    private void showAddCourierDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_courier, null);
        EditText nameInput = dialogView.findViewById(R.id.courier_name);
        EditText addressInput = dialogView.findViewById(R.id.courier_address);
        EditText contactInput = dialogView.findViewById(R.id.courier_contact);
        ImageView imageInput = dialogView.findViewById(R.id.courier_image);

        imageInput.setOnClickListener(v -> requestImagePermission());

        new AlertDialog.Builder(this)
                .setTitle("Add Courier")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    if (selectedImageUri != null) {
                        uploadImageToFirebaseStorage(selectedImageUri, downloadUrl -> {
                            saveCourierToFirestore(
                                    nameInput.getText().toString(),
                                    addressInput.getText().toString(),
                                    contactInput.getText().toString(),
                                    downloadUrl
                            );
                        });
                    } else {
                        Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showAddDeliveryManDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_deliveryman, null);
        EditText nameInput = dialogView.findViewById(R.id.deliveryman_name);
        EditText addressInput = dialogView.findViewById(R.id.deliveryman_address);
        EditText contactInput = dialogView.findViewById(R.id.deliveryman_contact);
        ImageView imageInput = dialogView.findViewById(R.id.deliveryman_image);

        imageInput.setOnClickListener(v -> requestImagePermission());

        new AlertDialog.Builder(this)
                .setTitle("Add Delivery Man")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    if (selectedImageUri != null) {
                        uploadImageToFirebaseStorage(selectedImageUri, downloadUrl -> {
                            saveDeliveryManToFirestore(
                                    nameInput.getText().toString(),
                                    addressInput.getText().toString(),
                                    contactInput.getText().toString(),
                                    downloadUrl
                            );
                        });
                    } else {
                        Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void requestImagePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) == PackageManager.PERMISSION_GRANTED) {
                openGallery();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, 101);
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                openGallery();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 102);
            }
        }
    }

    private void openGallery() {
        pickImageLauncher.launch("image/*");
    }

    private void uploadImageToFirebaseStorage(Uri imageUri, OnImageUploadCompleteListener listener) {
        StorageReference fileReference = storageReference.child(System.currentTimeMillis() + ".jpg");
        fileReference.putFile(imageUri)
                .addOnSuccessListener(taskSnapshot -> fileReference.getDownloadUrl()
                        .addOnSuccessListener(uri -> listener.onUploadComplete(uri.toString())))
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to upload image", Toast.LENGTH_SHORT).show());
    }


    private void saveCourierToFirestore(String name, String address, String contact, String imageUrl) {
        Map<String, Object> courierData = new HashMap<>();
        courierData.put("name", name);
        courierData.put("address", address);
        courierData.put("contact", contact);
        courierData.put("imageUrl", imageUrl);

        firestore.collection("Rentals")
                .document("Courier Service")
                .collection("Courier")
                .add(courierData)
                .addOnSuccessListener(documentReference -> Toast.makeText(this, "Courier added successfully!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to add courier", Toast.LENGTH_SHORT).show());
    }

    private void saveDeliveryManToFirestore(String name, String address, String contact, String imageUrl) {
        Map<String, Object> deliveryManData = new HashMap<>();
        deliveryManData.put("name", name);
        deliveryManData.put("address", address);
        deliveryManData.put("contact", contact);
        deliveryManData.put("imageUrl", imageUrl);

        firestore.collection("Rentals")
                .document("Courier Service")
                .collection("DeliveryMan")
                .add(deliveryManData)
                .addOnSuccessListener(documentReference -> Toast.makeText(this, "Delivery Man added successfully!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to add delivery man", Toast.LENGTH_SHORT).show());
    }

    interface OnImageUploadCompleteListener {
        void onUploadComplete(String downloadUrl);
    }
}

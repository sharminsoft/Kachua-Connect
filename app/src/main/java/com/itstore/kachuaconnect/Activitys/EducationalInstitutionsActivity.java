package com.itstore.kachuaconnect.Activitys;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;
import com.itstore.kachuaconnect.Fragments.AliaMadrasaFragment;
import com.itstore.kachuaconnect.Fragments.CNGFragment;
import com.itstore.kachuaconnect.Fragments.CollageFragment;
import com.itstore.kachuaconnect.Fragments.EtimkhanaMadrasaFragment;
import com.itstore.kachuaconnect.Fragments.HefjMadrasaFragment;
import com.itstore.kachuaconnect.Fragments.HighSchoolFragment;
import com.itstore.kachuaconnect.Fragments.KaomiMadrasaFragment;
import com.itstore.kachuaconnect.Fragments.KintarGardenFragment;
import com.itstore.kachuaconnect.Fragments.MohilaMadrasaFragment;
import com.itstore.kachuaconnect.Fragments.PraimarySchoolFragment;
import com.itstore.kachuaconnect.Fragments.TechnicalInstituteFragment;
import com.itstore.kachuaconnect.R;
import com.itstore.kachuaconnect.Utils.ImageUploadHelper;

import java.util.HashMap;
import java.util.Map;

public class EducationalInstitutionsActivity extends AppCompatActivity {

    FloatingActionButton addEducationalInstitutionsFloatingActionButton;
    TabLayout madrasha_tab_layout, schoolCollege_tab_layout;
    FrameLayout educationalInstitutionsFrameLayout;
    ImageView back_btn, search_btn;

    String itemName;
    TextView serviceName;

    private ImageUploadHelper imageUploadHelper;
    private Uri selectedImageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_educational_institutions);

        addEducationalInstitutionsFloatingActionButton = findViewById(R.id.addEducationalInstitutionsFloatingActionButton);
        madrasha_tab_layout = findViewById(R.id.madrasha_tab_layout);
        schoolCollege_tab_layout = findViewById(R.id.schoolCollege_tab_layout);
        educationalInstitutionsFrameLayout = findViewById(R.id.educationalInstitutionsFrameLayout);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);
        serviceName = findViewById(R.id.serviceName);

        itemName = getIntent().getStringExtra("itemName");
        serviceName.setText(itemName);

        imageUploadHelper = new ImageUploadHelper(this,
                registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        selectedImageUri = result.getData().getData();
                    }
                }),
                registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                    if (isGranted) {
                        imageUploadHelper.openImagePicker();
                    } else {
                        Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
                    }
                })
        );

        if (itemName.equals("মাদ্রাসা")) {
            madrasha_tab_layout.setVisibility(View.VISIBLE);
            schoolCollege_tab_layout.setVisibility(View.GONE);
        } else if (itemName.equals("স্কুল-কলেজ")) {
            madrasha_tab_layout.setVisibility(View.GONE);
            schoolCollege_tab_layout.setVisibility(View.VISIBLE);
        }

        back_btn.setOnClickListener(v -> finish());

        search_btn.setOnClickListener(v -> {
            Intent intent = new Intent(EducationalInstitutionsActivity.this, SearchActivity.class);
            startActivity(intent);
        });

        addEducationalInstitutionsFloatingActionButton.setOnClickListener(v -> showEducationalInstitutionsDialog());

        initializeMadrashaTabs();
        initializeSchoolCollageTabs();
    }

    private void showEducationalInstitutionsDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_educational_institution, null);

        // Dialog Elements
        ImageView institutionImage = dialogView.findViewById(R.id.institutionImage);
        TextView uploadImageText = dialogView.findViewById(R.id.uploadImageText);
        TextInputEditText institutionNameInput = dialogView.findViewById(R.id.institutionNameInput);
        Spinner institutionTypeSpinner = dialogView.findViewById(R.id.institutionTypeSpinner);
        TextInputEditText institutionDescriptionInput = dialogView.findViewById(R.id.institutionDescriptionInput);
        TextInputEditText institutionContactInput = dialogView.findViewById(R.id.institutionContactInput);
        Button saveButton = dialogView.findViewById(R.id.saveButton);
        Button cancelButton = dialogView.findViewById(R.id.cancelButton);

        // Spinner Data
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.institution_types, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        institutionTypeSpinner.setAdapter(adapter);

        // AlertDialog Setup
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        // Image Upload
        institutionImage.setOnClickListener(view -> imageUploadHelper.checkAndRequestPermission());

        // Save Button Action
        saveButton.setOnClickListener(view -> {
            String name = institutionNameInput.getText().toString();
            String type = institutionTypeSpinner.getSelectedItem().toString();
            String description = institutionDescriptionInput.getText().toString();
            String contact = institutionContactInput.getText().toString();

            if (name.isEmpty() || description.isEmpty() || contact.isEmpty()) {
                Toast.makeText(this, "সব তথ্য পূরণ করুন", Toast.LENGTH_SHORT).show();
            } else {
                saveInstitutionToFirestore(name, type, description, contact, selectedImageUri);
                dialog.dismiss();
            }
        });

        // Cancel Button Action
        cancelButton.setOnClickListener(view -> dialog.dismiss());

        dialog.show();
    }

    private void saveInstitutionToFirestore(String name, String type, String description, String contact, Uri imageUri) {
        if (imageUri == null) {
            Toast.makeText(this, "ছবি নির্বাচন করুন", Toast.LENGTH_SHORT).show();
            return;
        }

        imageUploadHelper.setCallback(new ImageUploadHelper.ImageUploadCallback() {
            @Override
            public void onImageUploaded(String imageUrl) {
                FirebaseFirestore db = FirebaseFirestore.getInstance();
                Map<String, Object> institutionData = new HashMap<>();
                institutionData.put("name", name);
                institutionData.put("type", type);
                institutionData.put("description", description);
                institutionData.put("contact", contact);
                institutionData.put("imageUrl", imageUrl);

                db.collection("Education").document("SchoolCollage")
                        .collection("EducationalInstitutions")
                        .add(institutionData)
                        .addOnSuccessListener(documentReference ->
                                Toast.makeText(EducationalInstitutionsActivity.this, "তথ্য সফলভাবে সংরক্ষণ করা হয়েছে", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e ->
                                Toast.makeText(EducationalInstitutionsActivity.this, "ডেটা সংরক্ষণে ব্যর্থ হয়েছে", Toast.LENGTH_SHORT).show());
            }

            @Override
            public void onError(String message) {
                Toast.makeText(EducationalInstitutionsActivity.this, "ছবি আপলোডে ব্যর্থ হয়েছে", Toast.LENGTH_SHORT).show();
            }
        });

        imageUploadHelper.uploadImage(imageUri, "EducationalInstitutions");
    }

    private void initializeMadrashaTabs() {
        replaceFragment(new HefjMadrasaFragment());

        madrasha_tab_layout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0:
                        replaceFragment(new HefjMadrasaFragment());
                        break;
                    case 1:
                        replaceFragment(new EtimkhanaMadrasaFragment());
                        break;
                    case 2:
                        replaceFragment(new AliaMadrasaFragment());
                        break;
                    case 3:
                        replaceFragment(new KaomiMadrasaFragment());
                        break;
                    case 4:
                        replaceFragment(new MohilaMadrasaFragment());
                        break;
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

    private void initializeSchoolCollageTabs() {
        replaceFragment(new PraimarySchoolFragment());

        schoolCollege_tab_layout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0:
                        replaceFragment(new PraimarySchoolFragment());
                        break;
                    case 1:
                        replaceFragment(new HighSchoolFragment());
                        break;
                    case 2:
                        replaceFragment(new CollageFragment());
                        break;
                    case 3:
                        replaceFragment(new KintarGardenFragment());
                        break;
                    case 4:
                        replaceFragment(new TechnicalInstituteFragment());
                        break;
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
        fragmentTransaction.replace(R.id.educationalInstitutionsFrameLayout, fragment);
        fragmentTransaction.commit();
    }
}

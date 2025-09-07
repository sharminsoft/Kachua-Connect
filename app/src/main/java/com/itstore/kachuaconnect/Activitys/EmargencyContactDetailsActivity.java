package com.itstore.kachuaconnect.Activitys;

import static java.security.AccessController.getContext;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.itstore.kachuaconnect.Adapters.AmbulanceAdapter;
import com.itstore.kachuaconnect.Adapters.PoliceContactAdapter;
import com.itstore.kachuaconnect.Fragments.BloodDonarFragment;
import com.itstore.kachuaconnect.Fragments.BloodSonggothonFragment;
import com.itstore.kachuaconnect.ModelClasses.AmbulanceDriverModel;
import com.itstore.kachuaconnect.ModelClasses.DonarModel;
import com.itstore.kachuaconnect.ModelClasses.EmargencyContactModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmargencyContactDetailsActivity extends AppCompatActivity {

    private ImageView back_btn, main_image, add_btn, open_website, open_facebook;
    private RecyclerView officer_list_recycler_view, ambulance_list_recycler_view;
    private PoliceContactAdapter policeContactAdapter;
    private List<EmargencyContactModel> emargencyContactModelList;
    private FirebaseFirestore firestore;
    String itemName;
    TextView serviceName;
    ScrollView scrollView;
    LinearLayout tab_item_lay;
    TabLayout tabLayout;

    AmbulanceAdapter ambulanceAdapter;
    List<AmbulanceDriverModel> ambulanceList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emargency_contact_details);

        back_btn = findViewById(R.id.back_btn);
        add_btn = findViewById(R.id.add_btn);
        main_image = findViewById(R.id.main_image);
        serviceName = findViewById(R.id.serviceName);
        open_website = findViewById(R.id.open_website);
        open_facebook = findViewById(R.id.open_facebook);
        scrollView = findViewById(R.id.scrollView);
        tab_item_lay = findViewById(R.id.tab_item_lay);
        officer_list_recycler_view = findViewById(R.id.officer_list_recycler_view);
        ambulance_list_recycler_view = findViewById(R.id.ambulance_list_recycler_view);

        itemName =getIntent().getStringExtra("itemName");

        if (itemName.equals("Police Station")) {
            main_image.setImageResource(R.drawable.kachua_thana);
            serviceName.setText("Police Station");
            tab_item_lay.setVisibility(View.GONE);
            add_btn.setVisibility(View.GONE);

        } else if (itemName.equals("Fire Service")) {
            main_image.setImageResource(R.drawable.kachua_fire_station);
            serviceName.setText("Fire Service");
            tab_item_lay.setVisibility(View.GONE);
            add_btn.setVisibility(View.GONE);

        } else if (itemName.equals("Ambulance Service")) {

            Glide.with(this).load("https://img.freepik.com/premium-photo/emergency-ambulance-car-fast-driving-night-city-downtown-district-with-motion-blur_177786-8516.jpg").placeholder(R.drawable.person).into(main_image);
            serviceName.setText("Ambulance Service");
            tab_item_lay.setVisibility(View.GONE);
            officer_list_recycler_view.setVisibility(View.GONE);

            ambulanceDetails();

            fetchAmbulanceDetails();

        } else if (itemName.equals("Electric Office")) {

            Glide.with(this).load("https://cdn.pixabay.com/photo/2024/03/22/16/48/ai-generated-8650102_960_720.jpg").placeholder(R.drawable.person).into(main_image);
            serviceName.setText("Electric Office");
            tab_item_lay.setVisibility(View.GONE);
            add_btn.setVisibility(View.GONE);


        } else if (itemName.equals("Blood")) {
            scrollView.setVisibility(View.GONE);
            Glide.with(this).load("https://thumbs.dreamstime.com/b/blood-cancer-cells-under-microscope-close-up-macro-ai-generative-design-background-instagram-facebook-wall-painting-art-323694755.jpg").placeholder(R.drawable.person).into(main_image);
            serviceName.setText("Blood");

            bloodDetails();



        }else if (itemName.equals("Human Rights")) {
            Glide.with(this).load("https://greenheart.org/wp-content/uploads/hr.png").placeholder(R.drawable.person).into(main_image);
            serviceName.setText("Human Rights");
            tab_item_lay.setVisibility(View.GONE);
            add_btn.setVisibility(View.GONE);



        }


        firestore = FirebaseFirestore.getInstance();
        emargencyContactModelList = new ArrayList<>();
        policeContactAdapter = new PoliceContactAdapter(this, emargencyContactModelList);

        officer_list_recycler_view.setLayoutManager(new LinearLayoutManager(this));
        officer_list_recycler_view.setAdapter(policeContactAdapter);

        back_btn.setOnClickListener(v -> finish());

        fetchOfficerDetails();

        tabLayout = findViewById(R.id.tab_layout);

        initializeTabs();
    }//=======================================

    private void fetchAmbulanceDetails() {

        ambulance_list_recycler_view.setLayoutManager(new LinearLayoutManager(this));
        ambulanceList = new ArrayList<>();
        ambulanceAdapter = new AmbulanceAdapter(ambulanceList);
        ambulance_list_recycler_view.setAdapter(ambulanceAdapter);


        FirebaseFirestore firestore = FirebaseFirestore.getInstance();

        firestore.collection("EmergencyContacts")
                .whereEqualTo("itemName", "Ambulance Service")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String documentId = document.getId();
                            firestore.collection("EmergencyContacts")
                                    .document(documentId)
                                    .collection("Ambulances")
                                    .get()
                                    .addOnCompleteListener(ambulanceTask -> {
                                        if (ambulanceTask.isSuccessful()) {
                                            for (QueryDocumentSnapshot ambulanceDoc : ambulanceTask.getResult()) {
                                                AmbulanceDriverModel ambulanceDriver = ambulanceDoc.toObject(AmbulanceDriverModel.class);
                                                ambulanceList.add(ambulanceDriver);
                                            }
                                            ambulanceAdapter.notifyDataSetChanged();
                                        }
                                    });
                        }
                    } else {
                        Toast.makeText((this), "কিছু সমস্যা হয়েছে।", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void ambulanceDetails() {
        add_btn.setOnClickListener(v -> {
            // AlertDialog এর জন্য LayoutInflater ব্যবহার
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_ambulance_driver, null);
            builder.setView(dialogView);

            // ডায়ালগের ইনপুট ফিল্ড আইডি গুলো সংযুক্ত করা
            EditText driverNameEditText = dialogView.findViewById(R.id.driver_name);
            EditText addressEditText = dialogView.findViewById(R.id.driver_address);
            EditText contact1EditText = dialogView.findViewById(R.id.contact1);
            EditText contact2EditText = dialogView.findViewById(R.id.contact2);
            Button saveButton = dialogView.findViewById(R.id.save_btn);

            AlertDialog alertDialog = builder.create();

            // সেভ বাটনে ক্লিক ইভেন্ট
            saveButton.setOnClickListener(v1 -> {
                String driverName = driverNameEditText.getText().toString().trim();
                String address = addressEditText.getText().toString().trim();
                String contact1 = contact1EditText.getText().toString().trim();
                String contact2 = contact2EditText.getText().toString().trim();

                // ইনপুট ফিল্ড চেক করা
                if (driverName.isEmpty() || address.isEmpty() || contact1.isEmpty() || contact2.isEmpty()) {
                    Toast.makeText(this, "সবগুলো ফিল্ড পূরণ করুন!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // DonarModel ব্যবহার করে ডেটা সংরক্ষণ
                AmbulanceDriverModel driver = new AmbulanceDriverModel(driverName, address, contact1, contact2);
                FirebaseFirestore firestore = FirebaseFirestore.getInstance();

                firestore.collection("EmergencyContacts")
                        .whereEqualTo("itemName", "Ambulance Service")
                        .get()
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful() && !task.getResult().isEmpty()) {
                                for (QueryDocumentSnapshot document : task.getResult()) {
                                    String documentId = document.getId();
                                    firestore.collection("EmergencyContacts")
                                            .document(documentId)
                                            .collection("Ambulances")
                                            .add(driver)
                                            .addOnSuccessListener(aVoid -> {
                                                Toast.makeText(this, "অ্যাম্বুলেন্স ড্রাইভার সফলভাবে যোগ হয়েছে!", Toast.LENGTH_SHORT).show();
                                                alertDialog.dismiss();
                                            })
                                            .addOnFailureListener(e -> {
                                                Toast.makeText(this, "ড্রাইভার যোগ করতে ব্যর্থ হয়েছে!", Toast.LENGTH_SHORT).show();
                                            });
                                }
                            } else {
                                Toast.makeText(this, "Ambulance Service ডেটা পাওয়া যায়নি!", Toast.LENGTH_SHORT).show();
                            }
                        });
            });

            alertDialog.show();
        });
    }


    private void bloodDetails() {
        add_btn.setOnClickListener(v -> {
            // Create AlertDialog
            AlertDialog.Builder builder = new AlertDialog.Builder(EmargencyContactDetailsActivity.this);
            builder.setTitle("আপনার অপশন নির্বাচন করুন");

            String[] options = {"সংগঠন যুক্ত করুন", "ডোনার যুক্ত করুন"};
            builder.setItems(options, (dialog, which) -> {
                if (which == 0) {
                    showAddOrganizationDialog();
                } else if (which == 1) {
                    showAddDonorDialog();
                }
            });

            builder.show();
        });
    }

    private void showAddOrganizationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(EmargencyContactDetailsActivity.this);
        builder.setTitle("সংগঠন যুক্ত করুন");

        // Inflate custom layout
        View view = getLayoutInflater().inflate(R.layout.dialog_add_organization, null);
        builder.setView(view);

        EditText orgName = view.findViewById(R.id.org_name);
        EditText orgArea = view.findViewById(R.id.org_area);
        EditText orgContact1 = view.findViewById(R.id.org_contact1);
        EditText orgContact2 = view.findViewById(R.id.org_contact2);
        EditText orgContact3 = view.findViewById(R.id.org_contact3);

        builder.setPositiveButton("সেভ করুন", (dialog, which) -> {
            String name = orgName.getText().toString().trim();
            String area = orgArea.getText().toString().trim();
            String contact1 = orgContact1.getText().toString().trim();
            String contact2 = orgContact2.getText().toString().trim();
            String contact3 = orgContact3.getText().toString().trim();

            if (!name.isEmpty() && !area.isEmpty() && !contact1.isEmpty()) {
                // Save to Firestore
                saveOrganizationToFirestore(name, area, contact1, contact2, contact3);
            } else {
                Toast.makeText(EmargencyContactDetailsActivity.this, "সকল তথ্য পূরণ করুন!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("বাতিল করুন", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void showAddDonorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(EmargencyContactDetailsActivity.this);
        builder.setTitle("ডোনার যুক্ত করুন");

        // Inflate custom layout
        View view = getLayoutInflater().inflate(R.layout.dialog_add_donor, null);
        builder.setView(view);

        EditText donorName = view.findViewById(R.id.donor_name);
        EditText bloodGroup = view.findViewById(R.id.blood_group);
        EditText address = view.findViewById(R.id.donor_address);
        EditText contact1 = view.findViewById(R.id.donor_contact1);
        EditText contact2 = view.findViewById(R.id.donor_contact2);

        builder.setPositiveButton("সেভ করুন", (dialog, which) -> {
            String name = donorName.getText().toString().trim();
            String group = bloodGroup.getText().toString().trim();
            String addr = address.getText().toString().trim();
            String contact1Value = contact1.getText().toString().trim();
            String contact2Value = contact2.getText().toString().trim();

            if (!name.isEmpty() && !group.isEmpty() && !contact1Value.isEmpty()) {
                // Save to Firestore
                saveDonorToFirestore(name, group, addr, contact1Value, contact2Value);
            } else {
                Toast.makeText(EmargencyContactDetailsActivity.this, "সকল তথ্য পূরণ করুন!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("বাতিল করুন", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void saveOrganizationToFirestore(String name, String area, String contact1, String contact2, String contact3) {
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();

        // Create a map for the organization data
        Map<String, Object> organization = new HashMap<>();
        organization.put("name", name);
        organization.put("area", area);
        organization.put("contact1", contact1);
        organization.put("contact2", contact2);
        organization.put("contact3", contact3);

        firestore.collection("EmergencyContacts")
                .whereEqualTo("itemName", "Blood")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String documentId = document.getId();
                            firestore.collection("EmergencyContacts")
                                    .document(documentId)
                                    .collection("Blood Songgothon")
                                    .add(organization)
                                    .addOnSuccessListener(aVoid -> Toast.makeText(EmargencyContactDetailsActivity.this, "সংগঠন সংরক্ষিত হয়েছে!", Toast.LENGTH_SHORT).show())
                                    .addOnFailureListener(e -> Log.e("FirestoreError", "Error adding organization", e));
                        }
                    }
                });
    }

    private void saveDonorToFirestore(String name, String group, String address, String contact1, String contact2) {
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();

        // Create a DonarModel object
        DonarModel donor = new DonarModel(name, group, address, contact1, contact2);

        firestore.collection("EmergencyContacts")
                .whereEqualTo("itemName", "Blood")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String documentId = document.getId();
                            firestore.collection("EmergencyContacts")
                                    .document(documentId)
                                    .collection("Blood Donar")
                                    .add(donor)
                                    .addOnSuccessListener(aVoid ->
                                            Toast.makeText(EmargencyContactDetailsActivity.this, "ডোনার সংরক্ষিত হয়েছে!", Toast.LENGTH_SHORT).show()
                                    )
                                    .addOnFailureListener(e ->
                                            Log.e("FirestoreError", "Error adding donor", e)
                                    );
                        }
                    }
                });
    }



    private void initializeTabs() {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        fragmentTransaction.add(R.id.tab_frame, new BloodSonggothonFragment());
        fragmentTransaction.commit();

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int tabPosition = tab.getPosition();

                if (tabPosition == 0) {
                    replaceFragment(new BloodSonggothonFragment());
                } else if (tabPosition == 1) {
                    replaceFragment(new BloodDonarFragment());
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
        fragmentTransaction.replace(R.id.tab_frame, fragment);
        fragmentTransaction.commit();
    }

    private void fetchOfficerDetails() {
        firestore.collection("EmergencyContacts")
                .whereEqualTo("itemName", itemName)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            // Access the "OfficerDetails" sub-collection
                            String documentId = document.getId();
                            fetchSubCollection(documentId);
                        }
                    } else {
                        Log.e("EmargencyContactDetails", "No matching document found", task.getException());
                    }
                });
    }

    private void fetchSubCollection(String documentId) {

        firestore.collection("EmergencyContacts")
                .document(documentId)
                .collection("OfficerDetails")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            EmargencyContactModel model = document.toObject(EmargencyContactModel.class);
                            emargencyContactModelList.add(model);
                        }
                        policeContactAdapter.notifyDataSetChanged();
                    } else {
                        Log.e("EmargencyContactDetails", "Error fetching sub-collection", task.getException());
                    }
                });
    }
}

package com.itstore.kachuaconnect.Activitys;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.itstore.kachuaconnect.Adapters.ParlorAdapter;
import com.itstore.kachuaconnect.ModelClasses.ParlorModel;
import com.itstore.kachuaconnect.R;

import java.util.ArrayList;
import java.util.List;

public class ParlorActivity extends AppCompatActivity {

    FloatingActionButton parlor_floatingActionButton;
    RecyclerView parlorList_recyclerView;
    ImageView back_btn, search_btn;

    FirebaseFirestore firestore;
    CollectionReference parlorRef;

    ParlorAdapter parlorAdapter;
    List<ParlorModel> parlorList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_parlor);

        parlor_floatingActionButton = findViewById(R.id.parlor_floatingActionButton);
        parlorList_recyclerView = findViewById(R.id.parlorList_recyclerView);
        back_btn = findViewById(R.id.back_btn);
        search_btn = findViewById(R.id.search_btn);

        firestore = FirebaseFirestore.getInstance();
        parlorRef = firestore.collection("HospitalHealthcare").document("Parlor").collection("ParlorDetails");

        parlorList = new ArrayList<>();
        parlorAdapter = new ParlorAdapter(this, parlorList);

        parlorList_recyclerView.setLayoutManager(new LinearLayoutManager(this));
        parlorList_recyclerView.setAdapter(parlorAdapter);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        search_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ParlorActivity.this, SearchActivity.class));

            }
        });

        // Load Parlor List from Firestore
        loadParlorList();

        // Floating Action Button Click Listener
        parlor_floatingActionButton.setOnClickListener(v -> showAddParlorDialog());
    }

    // Show AlertDialog for Adding Parlor
    private void showAddParlorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_parlor, null);
        builder.setView(dialogView);

        EditText parlorNameInput = dialogView.findViewById(R.id.parlorNameInput);
        EditText parlorAddressInput = dialogView.findViewById(R.id.parlorAddressInput);
        EditText parlorServicesInput = dialogView.findViewById(R.id.parlorServicesInput);
        EditText parlorContactInput = dialogView.findViewById(R.id.parlorContactInput);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String parlorName = parlorNameInput.getText().toString().trim();
            String parlorAddress = parlorAddressInput.getText().toString().trim();
            String parlorServices = parlorServicesInput.getText().toString().trim();
            String parlorContact = parlorContactInput.getText().toString().trim();

            if (TextUtils.isEmpty(parlorName) || TextUtils.isEmpty(parlorAddress) ||
                    TextUtils.isEmpty(parlorServices) || TextUtils.isEmpty(parlorContact)) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Save to Firestore
                saveParlorToFirestore(new ParlorModel(parlorName, parlorAddress, parlorServices, parlorContact));
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }

    // Save Parlor to Firestore
    private void saveParlorToFirestore(ParlorModel parlorModel) {
        parlorRef.add(parlorModel).addOnSuccessListener(documentReference -> {
            Toast.makeText(this, "Parlor added successfully", Toast.LENGTH_SHORT).show();
            // Reload Parlor List
            loadParlorList();
        }).addOnFailureListener(e -> {
            Toast.makeText(this, "Failed to add parlor: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        });
    }

    // Load Parlor List from Firestore
    private void loadParlorList() {
        parlorRef.get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                parlorList.clear();
                for (QueryDocumentSnapshot document : task.getResult()) {
                    ParlorModel parlor = document.toObject(ParlorModel.class);
                    parlorList.add(parlor);
                }
                parlorAdapter.notifyDataSetChanged();
            } else {
                Toast.makeText(this, "Failed to load parlors: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}

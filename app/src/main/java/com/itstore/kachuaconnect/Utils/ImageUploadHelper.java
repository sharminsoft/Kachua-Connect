package com.itstore.kachuaconnect.Utils;


import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.util.UUID;

public class ImageUploadHelper {
    private static final int STORAGE_PERMISSION_CODE = 100;
    private final Activity activity;
    private final Fragment fragment;
    private final ActivityResultLauncher<Intent> imagePickerLauncher;
    private final ActivityResultLauncher<String> permissionLauncher;
    private final FirebaseStorage storage;
    private ImageUploadCallback callback;

    public interface ImageUploadCallback {
        void onImageUploaded(String imageUrl);
        void onError(String message);
    }

    public ImageUploadHelper(Activity activity, ActivityResultLauncher<Intent> imagePickerLauncher,
                             ActivityResultLauncher<String> permissionLauncher) {
        this.activity = activity;
        this.fragment = null;
        this.imagePickerLauncher = imagePickerLauncher;
        this.permissionLauncher = permissionLauncher;
        this.storage = FirebaseStorage.getInstance();
    }

    public ImageUploadHelper(Fragment fragment, ActivityResultLauncher<Intent> imagePickerLauncher,
                             ActivityResultLauncher<String> permissionLauncher) {
        this.activity = fragment.getActivity();
        this.fragment = fragment;
        this.imagePickerLauncher = imagePickerLauncher;
        this.permissionLauncher = permissionLauncher;
        this.storage = FirebaseStorage.getInstance();
    }

    public void setCallback(ImageUploadCallback callback) {
        this.callback = callback;
    }

    public void checkAndRequestPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (!hasPermission(Manifest.permission.READ_MEDIA_IMAGES)) {
                permissionLauncher.launch(Manifest.permission.READ_MEDIA_IMAGES);
            } else {
                openImagePicker();
            }
        } else {
            if (!hasPermission(Manifest.permission.READ_EXTERNAL_STORAGE)) {
                requestLegacyPermission();
            } else {
                openImagePicker();
            }
        }
    }

    private boolean hasPermission(String permission) {
        return ContextCompat.checkSelfPermission(activity, permission) ==
                PackageManager.PERMISSION_GRANTED;
    }

    private void requestLegacyPermission() {
        ActivityCompat.requestPermissions(activity,
                new String[]{Manifest.permission.READ_EXTERNAL_STORAGE},
                STORAGE_PERMISSION_CODE);
    }

    public void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        imagePickerLauncher.launch(intent);
    }

    public void uploadImage(Uri imageUri, String folderPath) {
        if (imageUri == null) {
            callback.onError("No image selected");
            return;
        }

        String imageFileName = folderPath + "/" + UUID.randomUUID().toString() + ".jpg";
        StorageReference storageRef = storage.getReference().child(imageFileName);

        UploadTask uploadTask = storageRef.putFile(imageUri);
        uploadTask.continueWithTask(task -> {
            if (!task.isSuccessful()) {
                throw task.getException();
            }
            return storageRef.getDownloadUrl();
        }).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                String downloadUrl = task.getResult().toString();
                callback.onImageUploaded(downloadUrl);
            } else {
                callback.onError("Upload failed: " + task.getException().getMessage());
            }
        });
    }

    public void handlePermissionResult(int requestCode, String[] permissions,
                                       int[] grantResults) {
        if (requestCode == STORAGE_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openImagePicker();
            } else {
                Toast.makeText(activity, "Permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}

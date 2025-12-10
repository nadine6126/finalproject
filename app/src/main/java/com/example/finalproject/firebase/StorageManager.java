package com.example.finalproject.firebase;

import android.net.Uri;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

public class StorageManager {

    private final FirebaseStorage storage;

    public StorageManager() {
        storage = FirebaseStorage.getInstance();
    }

    // UPLOAD AUDIO FILE
    public void uploadAudio(String uid, Uri fileUri, OnCompleteListener<Uri> listener) {
        StorageReference ref = storage.getReference()
                .child("audio")
                .child(uid)
                .child(System.currentTimeMillis() + ".m4a");

        ref.putFile(fileUri)
                .continueWithTask(task -> ref.getDownloadUrl())
                .addOnCompleteListener(listener);
    }

    // DELETE AUDIO
    public void deleteAudio(String url, OnCompleteListener<Void> listener) {
        storage.getReferenceFromUrl(url)
                .delete()
                .addOnCompleteListener(listener);
    }
}


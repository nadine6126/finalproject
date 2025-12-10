package com.example.finalproject.firebase;


import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class FirestoreManager {

    private final FirebaseFirestore db;

    public FirestoreManager() {
        db = FirebaseFirestore.getInstance();
    }

    // SAVE USER ONBOARDING DATA
    public void saveUser(String uid, Map<String, Object> data, OnCompleteListener<Void> listener) {
        db.collection("users")
                .document(uid)
                .set(data)
                .addOnCompleteListener(listener);
    }

    // SAVE TAPE METADATA
    public void saveTape(String uid, Map<String, Object> data, OnCompleteListener<DocumentReference> listener) {
        db.collection("users")
                .document(uid)
                .collection("tapes")
                .add(data)
                .addOnCompleteListener(listener);
    }

    // GET ALL TAPES FOR USER
    public void getAllTapes(String uid, OnCompleteListener<?> listener) {
        db.collection("users")
                .document(uid)
                .collection("tapes")
                .get()
                .addOnCompleteListener((OnCompleteListener) listener);
    }

    // GET TAPES BY DATE
    public void getTapesByDate(String uid, String date, OnCompleteListener<?> listener) {
        db.collection("users")
                .document(uid)
                .collection("tapes")
                .whereEqualTo("date", date)
                .get()
                .addOnCompleteListener((OnCompleteListener) listener);
    }

    // UPDATE USER PROFILE
    public void updateUser(String uid, Map<String, Object> updates, OnCompleteListener<Void> listener) {
        db.collection("users")
                .document(uid)
                .update(updates)
                .addOnCompleteListener(listener);
    }
}


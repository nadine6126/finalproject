package com.example.finalproject;

import android.util.Log;

import okhttp3.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class SupabaseUploader {

    private static final OkHttpClient client = new OkHttpClient();

    private static final String SUPABASE_URL = "https://qbcvpcjpkcgeduppeekw.supabase.co";
    private static final String SUPABASE_KEY = "sb_publishable_yCrESi_K7GMyM5mwC4oa5Q_nEOHBoru";
    private static final String BUCKET = "audio";

    public static void uploadAudio(String userId, File file, UploadCallback callback) {

        String path = "tapes/" + userId + "/" + file.getName();

        try {
            // 🔥 DEBUG INFO
            Log.d("UPLOAD_DEBUG", "FILE PATH = " + file.getAbsolutePath());
            Log.d("UPLOAD_DEBUG", "FILE SIZE = " + file.length());
            Log.d("UPLOAD_DEBUG", "UPLOAD TO = " + BUCKET + "/" + path);

            // Read file into byte[]
            byte[] bytes = new byte[(int) file.length()];
            FileInputStream fis = new FileInputStream(file);
            fis.read(bytes);
            fis.close();

            RequestBody requestBody = RequestBody.create(
                    bytes,
                    MediaType.parse("audio/m4a")
            );

            // 🔥 COMPLETE HEADERS
            Request request = new Request.Builder()
                    .url(SUPABASE_URL + "/storage/v1/object/" + BUCKET + "/" + path)
                    .header("apikey", SUPABASE_KEY)
                    .header("Authorization", "Bearer " + SUPABASE_KEY)
                    .header("Content-Type", "audio/m4a")
                    .header("x-upsert", "true") // IMPORTANT
                    .put(requestBody)
                    .build();

            client.newCall(request).enqueue(new Callback() {

                @Override
                public void onFailure(Call call, IOException e) {
                    Log.e("UPLOAD_ERROR", "Request failed: " + e.getMessage());
                    callback.onError("Request failed: " + e.getMessage());
                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {

                    String responseBody = response.body() != null
                            ? response.body().string()
                            : "EMPTY_BODY";

                    Log.d("UPLOAD_RESPONSE", "CODE = " + response.code());
                    Log.d("UPLOAD_RESPONSE", "MESSAGE = " + response.message());
                    Log.d("UPLOAD_RESPONSE", "BODY = " + responseBody);

                    if (response.isSuccessful()) {

                        String publicUrl =
                                SUPABASE_URL + "/storage/v1/object/public/" + BUCKET + "/" + path;

                        Log.d("UPLOAD_SUCCESS", "Public URL = " + publicUrl);
                        callback.onSuccess(publicUrl);

                    } else {
                        callback.onError(
                                "Upload failed: "
                                        + response.code()
                                        + " | " + response.message()
                                        + " | body: " + responseBody
                        );
                    }
                }
            });

        } catch (Exception e) {
            Log.e("UPLOAD_EXCEPTION", e.getMessage());
            callback.onError("Exception: " + e.getMessage());
        }
    }

    public interface UploadCallback {
        void onSuccess(String url);
        void onError(String error);
    }
}

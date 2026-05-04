package com.example.appmascotas;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.List;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;


public class ApiClient {

    private static final String BASE_URL = "https://api-mascotas-4i9z.onrender.com/";
    private static final OkHttpClient client = new OkHttpClient();
    private static final Gson gson = new Gson();
    private static final MediaType JSON = MediaType.parse("application/json");

    // GET /mascotas — obtiene todas las mascotas
    public static List<Mascota> getMascotas() throws Exception {
        Request request = new Request.Builder()
                .url(BASE_URL + "mascotas/")
                .build();
        Response response = client.newCall(request).execute();
        String json = response.body() != null ? response.body().string() : "[]";
        return gson.fromJson(json, new TypeToken<List<Mascota>>() {
        }.getType());
    }

    // GET /mascotas/{id} — obtiene una mascota por ID
    public static Mascota getMascota(int id) throws Exception {
        final Mascota[] result = {null};
        Thread t = new Thread(() -> {
            try {
                Request request = new Request.Builder()
                        .url(BASE_URL + "mascotas/" + id)
                        .build();
                Response response = client.newCall(request).execute();
                String json = response.body() != null ? response.body().string() : "{}";
                result[0] = gson.fromJson(json, Mascota.class);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t.start();
        try {
            t.join();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result[0];
    }

    // POST /mascotas — crea una nueva mascota
    public static Mascota createMascota(Mascota mascota) throws Exception {
        final Mascota[] result = {null};
        Thread t = new Thread(() -> {
            try {
                Request request = new Request.Builder()
                        .url(BASE_URL + "mascotas/")
                        .post(RequestBody.create(gson.toJson(mascota), JSON))
                        .build();
                Response response = client.newCall(request).execute();
                ResponseBody body = response.body();
                String json = body != null ? body.string() : "{}";
                result[0] = gson.fromJson(json, Mascota.class);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t.start();
        try {
            t.join();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result[0];
    }

    // PUT /mascotas/{id} — actualiza una mascota
    public static Mascota updateMascota(int id, Mascota mascota) throws Exception {
        final Mascota[] result = {null};
        Thread t = new Thread(() -> {
            try {
                Request request = new Request.Builder()
                        .url(BASE_URL + "mascotas/" + id)
                        .put(RequestBody.create(gson.toJson(mascota), JSON))
                        .build();
                Response response = client.newCall(request).execute();
                String json = response.body() != null ? response.body().string() : "{}";
                result[0] = gson.fromJson(json, Mascota.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t.start();
        try {
            t.join();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result[0];

    }

    // DELETE /mascotas/{id} — elimina una mascota
    public static void deleteMascota(int id) throws Exception {
        Thread t = new Thread(() -> {
            try {
                Request request = new Request.Builder()
                        .url(BASE_URL + "mascotas/" + id)
                        .delete()
                        .build();
                client.newCall(request).execute();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        t.start();
        try {
            t.join();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

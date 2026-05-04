package com.example.appmascotas;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText txtId, txtNombre, txtEspecie, txtAlimento1, txtCantidad1, txtAlimento2, txtCantidad2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtId = findViewById(R.id.txtId);
        txtNombre = findViewById(R.id.txtNombre);
        txtEspecie = findViewById(R.id.txtEspecie);
        txtAlimento1 = findViewById(R.id.txtAlimento1);
        txtCantidad1 = findViewById(R.id.txtCantidad1);
        txtAlimento2 = findViewById(R.id.txtAlimento2);
        txtCantidad2 = findViewById(R.id.txtCantidad2);
    }

    public void cmdCreate_onClick(View v) {
        Mascota mascota = new Mascota();
        mascota.nombre = txtNombre.getText().toString();
        mascota.especie = txtEspecie.getText().toString();
        List<RegistroComidas> registroComidas = new ArrayList<>();
        if (!txtAlimento1.getText().toString().isEmpty() && !txtCantidad1.getText().toString().isEmpty()){
            RegistroComidas registro = new RegistroComidas();
            registro.alimento = txtAlimento1.getText().toString();
            registro.cantidad = Double.parseDouble(txtCantidad1.getText().toString());
            registroComidas.add(registro);
        }
        if (!txtAlimento2.getText().toString().isEmpty() && !txtCantidad2.getText().toString().isEmpty()){
            RegistroComidas registro = new RegistroComidas();
            registro.alimento = txtAlimento2.getText().toString();
            registro.cantidad = Double.parseDouble(txtCantidad2.getText().toString());
            registroComidas.add(registro);
        }
        mascota.registroComidas = registroComidas;
        try {
            Mascota nuevo = ApiClient.createMascota(mascota);
            if (nuevo != null)
                Toast.makeText(this, "Datos creados en la API",
                        Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, "No se pudo crear los datos en la API",
                        Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public void cmdRead_onClick(View v) {
        try {
            Mascota mascota = ApiClient.getMascota(Integer.parseInt(txtId.getText().toString()));

            if (mascota != null && mascota.id != 0) {
                txtNombre.setText(mascota.nombre);
                txtEspecie.setText(mascota.especie);
                if (mascota.registroComidas != null) {
                    if (mascota.registroComidas.size() > 0) {
                        txtAlimento1.setText(mascota.registroComidas.get(0).alimento);
                        txtCantidad1.setText(String.valueOf(mascota.registroComidas.get(0).cantidad));
                    }
                    if (mascota.registroComidas.size() > 1) {
                        txtAlimento2.setText(mascota.registroComidas.get(1).alimento);
                        txtCantidad2.setText(String.valueOf(mascota.registroComidas.get(1).cantidad));
                    }
                }
            } else {
                Toast.makeText(this, "No se pudo obtener los datos de la API",
                        Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();

        }
    }

    public void cmdUpdate_onClick(View v) {
        try {
            Mascota mascota = new Mascota();
            mascota.id = Integer.parseInt(txtId.getText().toString());
            mascota.nombre = txtNombre.getText().toString();
            mascota.especie = txtEspecie.getText().toString();
            List<RegistroComidas> registroComidas = new ArrayList<>();
            if (!txtAlimento1.getText().toString().isEmpty() && !txtCantidad1.getText().toString().isEmpty()){
                RegistroComidas registro = new RegistroComidas();
                registro.alimento = txtAlimento1.getText().toString();
                registro.cantidad = Double.parseDouble(txtCantidad1.getText().toString());
                registroComidas.add(registro);
            }
            if (!txtAlimento2.getText().toString().isEmpty() && !txtCantidad2.getText().toString().isEmpty()){
                RegistroComidas registro = new RegistroComidas();
                registro.alimento = txtAlimento2.getText().toString();
                registro.cantidad = Double.parseDouble(txtCantidad2.getText().toString());
                registroComidas.add(registro);
            }
            mascota.registroComidas = registroComidas;

            Mascota mascotaUpdated = ApiClient.updateMascota(mascota.id, mascota);
            if (mascotaUpdated != null && mascotaUpdated.id == mascota.id)
                Toast.makeText(this, "Datos actualizados", Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, "Datos NO actualizados", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public void cmdDelete_onClick(View v) {
        try {
            int idMascota = Integer.parseInt(txtId.getText().toString());
            ApiClient.deleteMascota(idMascota);
            txtId.setText("");
            txtNombre.setText("");
            txtEspecie.setText("");
            txtAlimento1.setText("");
            txtCantidad1.setText("");
            txtAlimento2.setText("");
            txtCantidad2.setText("");
            Toast.makeText(this, "Registro eliminado", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
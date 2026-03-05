package com.example.aplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.aplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Aplicamos animación de entrada al CardView
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        binding.cardLogin.startAnimation(fadeIn);
        binding.ivLogo.startAnimation(fadeIn);

        binding.btnIniciarSesion.setOnClickListener(v -> validarIngreso());
    }

    private void validarIngreso() {
        String correo = binding.etCorreo.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        boolean error = false;

        if (correo.isEmpty()) {
            binding.tilCorreo.setError("El correo es obligatorio");
            error = true;
        } else {
            binding.tilCorreo.setError(null);
        }

        if (password.isEmpty()) {
            binding.tilPassword.setError("La contraseña es obligatoria");
            error = true;
        } else {
            binding.tilPassword.setError(null);
        }

        if (error) return;

        // Credenciales simuladas
        if (correo.equals("admin") && password.equals("1234")) {
            irASegundoActivity();
        } else {
            Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
        }
    }

    private void irASegundoActivity() {
        Intent intent = new Intent(this, SegundoActivity.class);
        startActivity(intent);
        // Transición personalizada entre pantallas
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }
}
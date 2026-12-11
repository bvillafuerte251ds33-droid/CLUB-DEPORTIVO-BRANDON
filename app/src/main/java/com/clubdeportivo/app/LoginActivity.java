package com.clubdeportivo.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.clubdeportivo.app.data.executor.AppExecutors;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {
    private DatabaseHelper db;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_login);
        db = new DatabaseHelper(this);
        TextInputEditText email = findViewById(R.id.etEmail), pass = findViewById(R.id.etPassword);
        TextInputLayout emailBox = findViewById(R.id.tilEmail), passBox = findViewById(R.id.tilPassword);
        Button login = findViewById(R.id.btnIngresar);
        login.setOnClickListener(v -> {
            String e = email.getText() == null ? "" : email.getText().toString().trim();
            String p = pass.getText() == null ? "" : pass.getText().toString();
            emailBox.setError(null); passBox.setError(null);
            if (e.isEmpty()) { emailBox.setError("Ingresa tu correo"); return; }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()) { emailBox.setError("Ingresa un correo válido"); return; }
            if (p.isEmpty()) { passBox.setError("Ingresa tu contraseña"); return; }
            login.setEnabled(false); login.setText("VERIFICANDO...");
            AppExecutors.getInstance().diskIO().execute(() -> {
                DatabaseHelper.User user = db.login(e, p);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    login.setEnabled(true); login.setText("INICIAR SESIÓN");
                    if (user == null) {
                        Toast.makeText(this, "Correo, contraseña incorrectos o cuenta inactiva", Toast.LENGTH_LONG).show();
                        return;
                    }
                    Intent i = new Intent(this, DashboardActivity.class);
                    i.putExtra("user_id", user.id); i.putExtra("user_dni", user.dni);
                    i.putExtra("user_email", user.email); i.putExtra("user_role", user.role);
                    startActivity(i); finish();
                });
            });
        });
        findViewById(R.id.btnOlvide).setOnClickListener(v ->
                Toast.makeText(this, "Solicita al administrador que restablezca tu contraseña.", Toast.LENGTH_LONG).show());
    }
}

package com.example.pt3;

import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // Contadores para cada método del ciclo de vida
    private int onCreateCount = 0;
    private int onStartCount = 0;
    private int onRestartCount = 0;
    private int onResumeCount = 0;
    private int onPauseCount = 0;
    private int onStopCount = 0;
    private int onDestroyCount = 0;

    // TextViews para mostrar los contadores y el título
    private TextView txtTitle, txtCreate, txtStart, txtRestart, txtResume, txtPause, txtStop, txtDestroy;

    // Botones para cambiar el idioma
    private Button btnEnglish, btnEspañol, btnCatalan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar los TextViews
        txtTitle = findViewById(R.id.txtTitle);
        txtCreate = findViewById(R.id.txtCreate);
        txtStart = findViewById(R.id.txtStart);
        txtRestart = findViewById(R.id.txtRestart);
        txtResume = findViewById(R.id.txtResume);
        txtPause = findViewById(R.id.txtPause);
        txtStop = findViewById(R.id.txtStop);
        txtDestroy = findViewById(R.id.txtDestroy);

        // Inicializar los botones
        btnEnglish = findViewById(R.id.btnEnglish);
        btnEspañol = findViewById(R.id.btnEspañol);
        btnCatalan = findViewById(R.id.btnCatalan);

        // Contador onCreate
        onCreateCount++;
        updateUI();

        // Listener para cambiar a inglés
        btnEnglish.setOnClickListener(v -> changeLanguage("en"));

        // Listener para cambiar a español
        btnEspañol.setOnClickListener(v -> changeLanguage("es"));

        // Listener para cambiar a catalán
        btnCatalan.setOnClickListener(v -> changeLanguage("ca"));
    }

    @Override
    protected void onStart() {
        super.onStart();
        onStartCount++;
        updateUI();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        onRestartCount++;
        updateUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        onResumeCount++;
        updateUI();
    }

    @Override
    protected void onPause() {
        super.onPause();
        onPauseCount++;
        updateUI();
    }

    @Override
    protected void onStop() {
        super.onStop();
        onStopCount++;
        updateUI();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        onDestroyCount++;
        updateUI();
    }

    // Método para actualizar todos los TextViews con los contadores correspondientes
    private void updateUI() {
        try {
            txtTitle.setText(getString(R.string.title));  // Actualiza el título
            txtCreate.setText(getString(R.string.on_create_text, onCreateCount));
            txtStart.setText(getString(R.string.on_start_text, onStartCount));
            txtRestart.setText(getString(R.string.on_restart_text, onRestartCount));
            txtResume.setText(getString(R.string.on_resume_text, onResumeCount));
            txtPause.setText(getString(R.string.on_pause_text, onPauseCount));
            txtStop.setText(getString(R.string.on_stop_text, onStopCount));
            txtDestroy.setText(getString(R.string.on_destroy_text, onDestroyCount));
        } catch (Exception e) {
            Log.e("MainActivity", "Error actualizando los TextViews", e);
        }
    }

    // Método para cambiar el idioma de la aplicación
    private void changeLanguage(String languageCode) {
        // Cambiar la configuración regional
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);

        // Configurar el idioma en la aplicación
        Configuration config = new Configuration();
        config.setLocale(locale);

        // Aplicar la configuración
        getBaseContext().getResources().updateConfiguration(config, getResources().getDisplayMetrics());

        Intent intent = getIntent();
        finish();
        startActivity(intent);
        // Actualizar la UI después de cambiar el idioma
        updateUI();
    }
}

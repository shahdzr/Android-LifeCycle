package com.example.lifecyclemanager;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextName;
    private TextView textViewState;
    private TextView textViewSavedText;
    private View mainLayout;

    private static final String PREFS_NAME = "LifeCyclePrefs";
    private static final String KEY_TEXT = "saved_text";
    private static final String KEY_COLOR = "saved_color";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط عناصر الواجهة
        mainLayout = findViewById(R.id.mainLayout);
        editTextName = findViewById(R.id.editTextName);
        textViewState = findViewById(R.id.textViewState);
        textViewSavedText = findViewById(R.id.textViewSavedText);

        Button buttonRed = findViewById(R.id.buttonRed);
        Button buttonGreen = findViewById(R.id.buttonGreen);
        Button buttonBlue = findViewById(R.id.buttonBlue);
        Button buttonWhite = findViewById(R.id.buttonWhite);
        Button buttonExit = findViewById(R.id.buttonExit);

        buttonRed.setOnClickListener(v -> mainLayout.setBackgroundColor(android.graphics.Color.RED));
        buttonGreen.setOnClickListener(v -> mainLayout.setBackgroundColor(android.graphics.Color.GREEN));
        buttonBlue.setOnClickListener(v -> mainLayout.setBackgroundColor(android.graphics.Color.BLUE));
        buttonWhite.setOnClickListener(v -> mainLayout.setBackgroundColor(android.graphics.Color.WHITE));

        buttonExit.setOnClickListener(v -> finish());

        // استرجاع البيانات المحفوظة سابقاً
        loadData();

        updateState("onCreate");
    }

    @Override
    protected void onStart() {
        super.onStart();
        updateState("onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateState("onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        saveData();
        updateState("onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        saveData();
        updateState("onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        updateState("onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        updateState("onDestroy");
    }

    // دالة موحّدة لتحديث النص وعرض الـ Toast
    private void updateState(String eventName) {
        textViewState.setText("Current State:\n" + eventName);
        Toast.makeText(this, eventName, Toast.LENGTH_SHORT).show();
    }

    // حفظ النص ولون الخلفية في SharedPreferences
    private void saveData() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_TEXT, editTextName.getText().toString());

        android.graphics.drawable.ColorDrawable background =
                (android.graphics.drawable.ColorDrawable) mainLayout.getBackground();
        int color = (background != null) ? background.getColor() : android.graphics.Color.WHITE;
        editor.putInt(KEY_COLOR, color);

        editor.apply();
    }

    // استرجاع النص ولون الخلفية من SharedPreferences
    private void loadData() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String savedText = prefs.getString(KEY_TEXT, "");
        int savedColor = prefs.getInt(KEY_COLOR, android.graphics.Color.WHITE);

        editTextName.setText(savedText);
        textViewSavedText.setText("Saved Text: " + savedText);
        mainLayout.setBackgroundColor(savedColor);
    }
}
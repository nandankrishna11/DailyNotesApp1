package com.example.dailynotesapp.ui.login;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.dailynotesapp.R;
import com.example.dailynotesapp.ui.notes.NotesActivity;

public class LoginActivity extends AppCompatActivity {

    public static final String PREF_NAME = "daily_notes_prefs";
    public static final String KEY_IS_LOGGED_IN = "is_logged_in";
    public static final String KEY_USERNAME = "username";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (isAlreadyLoggedIn()) {
            openNotesScreen();
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        EditText editTextUsername = findViewById(R.id.editTextUsername);
        Button buttonLogin = findViewById(R.id.buttonLogin);

        buttonLogin.setOnClickListener(view -> {
            String username = editTextUsername.getText().toString().trim();

            if (TextUtils.isEmpty(username)) {
                Toast.makeText(this, R.string.empty_username, Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences preferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
            preferences.edit()
                    .putBoolean(KEY_IS_LOGGED_IN, true)
                    .putString(KEY_USERNAME, username)
                    .apply();

            openNotesScreen();
            finish();
        });
    }

    private boolean isAlreadyLoggedIn() {
        SharedPreferences preferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        return preferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    private void openNotesScreen() {
        Intent intent = new Intent(this, NotesActivity.class);
        startActivity(intent);
    }
}

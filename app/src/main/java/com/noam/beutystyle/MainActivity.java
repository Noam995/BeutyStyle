package com.noam.beutystyle;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.noam.beutystyle.models.User;

public class MainActivity extends AppCompatActivity {

    private EditText etFirstName, etLastName, etPassword;
    private Button btnSubmit;
    private TextView tvFormHeader, tvSwitchMode;

    private boolean isRegisterMode = true; // true = מצב הרשמה, false = מצב התחברות
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etPassword = findViewById(R.id.etPassword);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvFormHeader = findViewById(R.id.tvFormHeader);
        tvSwitchMode = findViewById(R.id.tvSwitchMode);

        sharedPreferences = getSharedPreferences("BeautyStylePrefs", MODE_PRIVATE);

        // מעבר בין מצב הרשמה למצב התחברות (שלושת השדות נשארים תמיד גלויים)
        tvSwitchMode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isRegisterMode = !isRegisterMode;
                if (isRegisterMode) {
                    tvFormHeader.setText("יצירת חשבון חדש");
                    btnSubmit.setText("הרשמה והמשך");
                    tvSwitchMode.setText("כבר רשומה? לחצי כאן להתחברות");
                } else {
                    tvFormHeader.setText("התחברות למערכת");
                    btnSubmit.setText("התחברות");
                    tvSwitchMode.setText("עדיין אין לך חשבון? לחצי כאן להרשמה");
                }
            }
        });

        // לחיצה על כפתור השליחה
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String firstName = etFirstName.getText().toString().trim();
                String lastName = etLastName.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (firstName.isEmpty() || lastName.isEmpty() || password.isEmpty()) {
                    Toast.makeText(MainActivity.this, "נא למלא שם פרטי, שם משפחה וסיסמה", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (isRegisterMode) {
                    if (password.length() < 4) {
                        Toast.makeText(MainActivity.this, "הסיסמה חייבת להכיל לפחות 4 תווים", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    User newUser = new User(firstName, lastName, password);

                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("firstName", newUser.getFirstName());
                    editor.putString("lastName", newUser.getLastName());
                    editor.putString("password", newUser.getPassword());
                    editor.apply();

                    Toast.makeText(MainActivity.this, "נרשמת בהצלחה!", Toast.LENGTH_SHORT).show();
                    goToHome();
                } else {
                    String savedFirstName = sharedPreferences.getString("firstName", "");
                    String savedLastName = sharedPreferences.getString("lastName", "");
                    String savedPassword = sharedPreferences.getString("password", "");

                    if (firstName.equals(savedFirstName) && lastName.equals(savedLastName) && password.equals(savedPassword)) {
                        Toast.makeText(MainActivity.this, "התחברת בהצלחה!", Toast.LENGTH_SHORT).show();
                        goToHome();
                    } else {
                        Toast.makeText(MainActivity.this, "שם מלא או סיסמה שגויים", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }

    private void goToHome() {
        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
        startActivity(intent);
        finish();
    }
}
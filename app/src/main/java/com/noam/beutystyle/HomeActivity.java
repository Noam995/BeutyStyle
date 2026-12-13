package com.noam.beutystyle;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private TextView tvWelcomeUser, tvLogout;
    private Button btnBookAppointment, btnTreatments, btnMyAppointments, btnAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        tvLogout = findViewById(R.id.tvLogout);
        btnBookAppointment = findViewById(R.id.btnBookAppointment);
        btnTreatments = findViewById(R.id.btnTreatments);
        btnMyAppointments = findViewById(R.id.btnMyAppointments);
        btnAbout = findViewById(R.id.btnAbout);

        // שליפת שם המשתמשת שנשמר בזיכרון בעת ההרשמה
        SharedPreferences sharedPreferences = getSharedPreferences("BeautyStylePrefs", MODE_PRIVATE);
        String firstName = sharedPreferences.getString("firstName", "אורחת");
        tvWelcomeUser.setText("שלום, " + firstName);

        // מעבר למסך אודות
        btnAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, AboutActivity.class);
                startActivity(intent);
            }
        });

        // מעבר למסך טיפולים
        btnTreatments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "מסך הטיפולים יחובר בהמשך", Toast.LENGTH_SHORT).show();
            }
        });

        // מעבר למסך קביעת תור
        btnBookAppointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "מסך קביעת תור יחובר בהמשך", Toast.LENGTH_SHORT).show();
            }
        });

        // מעבר למסך התורים שלי
        btnMyAppointments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "מסך התורים שלי יחובר בהמשך", Toast.LENGTH_SHORT).show();
            }
        });

        // התנתקות וחזרה למסך ההתחברות
        tvLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
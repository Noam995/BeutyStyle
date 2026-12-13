package com.noam.beutystyle;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        CardView cardLogo = findViewById(R.id.cardLogoSplash);
        TextView tvTitle = findViewById(R.id.tvSplashTitle);
        TextView tvSubtitle = findViewById(R.id.tvSplashSubtitle);

        // מצב התחלתי לפני האנימציה (שקוף וקטן)
        cardLogo.setAlpha(0f);
        cardLogo.setScaleX(0.5f);
        cardLogo.setScaleY(0.5f);

        tvTitle.setAlpha(0f);
        tvTitle.setTranslationY(40f);

        tvSubtitle.setAlpha(0f);
        tvSubtitle.setTranslationY(40f);

        // אנימציית כניסה קפיצית ללוגו
        cardLogo.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(1000)
                .setInterpolator(new OvershootInterpolator())
                .start();

        // אנימציית הופעה מלמטה לכותרות
        tvTitle.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(800)
                .setStartDelay(300)
                .start();

        tvSubtitle.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(800)
                .setStartDelay(500)
                .start();

        // מעבר אוטומטי למסך ההרשמה/התחברות אחרי 2.5 שניות
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        }, 2500);
    }
}
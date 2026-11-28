package com.saarim.potspot.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import androidx.appcompat.app.AppCompatActivity;

import com.saarim.potspot.R;

public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY_MS = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        TextView tvAppName = findViewById(R.id.tvAppName);
        SpannableString appName = new SpannableString("PotSpot");
        appName.setSpan(new ForegroundColorSpan(Color.BLACK), 0, 3,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        appName.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.spot_color)), 3, 7,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        tvAppName.setText(appName);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, SPLASH_DELAY_MS);
    }
}
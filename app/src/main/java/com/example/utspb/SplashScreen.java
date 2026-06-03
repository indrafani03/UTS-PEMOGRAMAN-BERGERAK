package com.example.utspb;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

/**
 * SplashScreen adalah halaman pembuka aplikasi.
 * Menampilkan logo + nama aplikasi selama 3 detik,
 * lalu otomatis berpindah ke halaman Login.
 */
public class SplashScreen extends AppCompatActivity {

    // Lama splash screen ditampilkan (dalam milidetik) = 3 detik
    private static final long DURASI_SPLASH = 3000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        // Handler dipakai untuk menunda eksekusi kode selama 3 detik
        // tanpa memblokir UI (tidak boleh pakai Thread.sleep di main thread).
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Pindah dari SplashScreen ke halaman Login
            startActivity(new Intent(SplashScreen.this, Login.class));
            // finish() agar SplashScreen tidak bisa diakses lagi dengan tombol back
            finish();
        }, DURASI_SPLASH);
    }
}

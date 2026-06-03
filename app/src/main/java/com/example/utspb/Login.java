package com.example.utspb;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.utspb.databinding.ActivityLoginBinding;

/**
 * Halaman Login (tema INFO KAMPUS).
 * Terdapat 3 input: username, password, dan status (Spinner: Admin / User).
 * - Username & password yang benar sudah ditentukan (USERNAME_BENAR / PASSWORD_BENAR).
 * - Status menentukan hak akses di Dashboard (Admin = semua fitur, User = sebagian).
 * - Tombol mata untuk menampilkan/menyembunyikan password.
 * - Tombol Reset untuk mengosongkan input.
 * - Link "Buat disini" untuk menuju halaman Register.
 */
public class Login extends AppCompatActivity {

    // Kredensial yang valid untuk bisa login.
    private static final String USERNAME_BENAR = "admin";
    private static final String PASSWORD_BENAR = "12345";

    private ActivityLoginBinding binding;

    // Menandai apakah password sedang terlihat atau tidak.
    private boolean passwordTerlihat = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ---- Mengisi Spinner status dengan 2 pilihan: Admin dan User ----
        String[] daftarStatus = {"Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, daftarStatus);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerStatus.setAdapter(adapter);

        // ---- Tombol mata: tampilkan / sembunyikan password ----
        binding.btnTogglePassword.setOnClickListener(v -> togglePassword());

        // ---- Tombol Login ----
        binding.btnLogin.setOnClickListener(v -> prosesLogin());

        // ---- Tombol Reset: kosongkan semua input ----
        binding.btnReset.setOnClickListener(v -> {
            binding.etUsername.setText("");
            binding.etPassword.setText("");
            binding.spinnerStatus.setSelection(0);
        });

        // ---- Link menuju halaman Register ----
        binding.tvKeRegister.setOnClickListener(v ->
                startActivity(new Intent(Login.this, Register.class)));
    }

    /**
     * Mengubah password antara terlihat dan tersembunyi, sekaligus mengganti ikon mata.
     */
    private void togglePassword() {
        if (passwordTerlihat) {
            // Sembunyikan password
            binding.etPassword.setInputType(
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            binding.btnTogglePassword.setImageResource(R.drawable.ic_visibility_off);
        } else {
            // Tampilkan password
            binding.etPassword.setInputType(
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            binding.btnTogglePassword.setImageResource(R.drawable.ic_visibility);
        }
        passwordTerlihat = !passwordTerlihat;
        // Pindahkan kursor ke akhir teks agar tidak loncat ke depan.
        binding.etPassword.setSelection(binding.etPassword.getText().length());
    }

    /**
     * Memvalidasi input lalu berpindah ke Dashboard jika benar.
     */
    private void prosesLogin() {
        String username = binding.etUsername.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        String status = binding.spinnerStatus.getSelectedItem().toString();

        // Pastikan input tidak kosong.
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username dan password tidak boleh kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        // Cek apakah username & password cocok dengan yang sudah ditentukan.
        if (username.equals(USERNAME_BENAR) && password.equals(PASSWORD_BENAR)) {
            // Berhasil login -> kirim username & status ke Dashboard lewat Intent extra.
            Intent intent = new Intent(Login.this, Dashboard.class);
            intent.putExtra(Dashboard.EXTRA_USERNAME, username);
            intent.putExtra(Dashboard.EXTRA_STATUS, status);
            startActivity(intent);
            finish(); // tutup Login agar tidak kembali ke sini saat menekan back
        } else {
            Toast.makeText(this, "Username atau password salah!", Toast.LENGTH_SHORT).show();
        }
    }
}

package com.example.utspb;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

import com.example.utspb.databinding.ActivityRegisterBinding;

/**
 * Halaman Register (tema INFO KAMPUS).
 * Sesuai ketentuan studi kasus: tombol "Register" TIDAK melakukan aksi apa pun.
 * Yang berfungsi hanya: tombol mata password, tombol Reset, dan link kembali ke Login.
 */
public class Register extends AppCompatActivity {

    private ActivityRegisterBinding binding;
    private boolean passwordTerlihat = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ---- Spinner status: Admin / User ----
        String[] daftarStatus = {"Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, daftarStatus);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerStatusReg.setAdapter(adapter);

        // ---- Tombol mata: tampilkan / sembunyikan password ----
        binding.btnTogglePasswordReg.setOnClickListener(v -> togglePassword());

        // Tombol Register sengaja dibiarkan tanpa aksi (sesuai ketentuan soal).
        // binding.btnDaftar tidak diberi OnClickListener.

        // ---- Tombol Reset: kosongkan semua input ----
        binding.btnResetReg.setOnClickListener(v -> {
            binding.etUsernameReg.setText("");
            binding.etPasswordReg.setText("");
            binding.spinnerStatusReg.setSelection(0);
        });

        // ---- Link kembali ke halaman Login ----
        binding.tvKeLogin.setOnClickListener(v -> {
            startActivity(new Intent(Register.this, Login.class));
            finish();
        });
    }

    /**
     * Mengubah password antara terlihat dan tersembunyi, sekaligus mengganti ikon mata.
     */
    private void togglePassword() {
        if (passwordTerlihat) {
            binding.etPasswordReg.setInputType(
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            binding.btnTogglePasswordReg.setImageResource(R.drawable.ic_visibility_off);
        } else {
            binding.etPasswordReg.setInputType(
                    InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            binding.btnTogglePasswordReg.setImageResource(R.drawable.ic_visibility);
        }
        passwordTerlihat = !passwordTerlihat;
        binding.etPasswordReg.setSelection(binding.etPasswordReg.getText().length());
    }
}

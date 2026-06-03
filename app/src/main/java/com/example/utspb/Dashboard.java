package com.example.utspb;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.utspb.databinding.ActivityDashboardBinding;

/**
 * Halaman Dashboard (tema INFO KAMPUS).
 * - Menerima username & status dari halaman Login (lewat Intent extra).
 * - Header berisi judul "Dashboard" dan tombol Logout.
 * - 3 menu di bawah (BottomNavigationView) masing-masing diisi sebuah Fragment.
 * - Hak akses fitur dibedakan berdasarkan status (Admin / User) di dalam fragment.
 */
public class Dashboard extends AppCompatActivity {

    // Kunci (key) untuk mengambil data yang dikirim dari Login lewat Intent.
    public static final String EXTRA_USERNAME = "extra_username";
    public static final String EXTRA_STATUS = "extra_status";

    private ActivityDashboardBinding binding;

    // Data pengguna yang sedang login, disimpan agar bisa dipakai semua fragment.
    private String username;
    private String status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Ambil data username & status yang dikirim dari halaman Login.
        username = getIntent().getStringExtra(EXTRA_USERNAME);
        status = getIntent().getStringExtra(EXTRA_STATUS);

        // Tombol Logout pada header.
        binding.btnLogout.setOnClickListener(v -> logout());

        // Tampilkan fragment pertama (Menu 1 / Beranda) saat dashboard dibuka.
        if (savedInstanceState == null) {
            gantiFragment(BerandaFragment.newInstance(username, status));
        }

        // ---- Atur perpindahan fragment lewat menu bawah ----
        binding.bottomNav.setOnItemSelectedListener(item -> {
            Fragment fragmentDipilih;
            int id = item.getItemId();

            if (id == R.id.menu_beranda) {
                fragmentDipilih = BerandaFragment.newInstance(username, status);
            } else if (id == R.id.menu_buku) {
                fragmentDipilih = BukuFragment.newInstance(username, status);
            } else { // R.id.menu_profil
                fragmentDipilih = ProfilFragment.newInstance(username, status);
            }

            gantiFragment(fragmentDipilih);
            return true;
        });
    }

    /**
     * Mengganti isi container dengan fragment yang dipilih.
     */
    private void gantiFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container_fragment, fragment)
                .commit();
    }

    /**
     * Logout: kembali ke halaman Login dan hapus seluruh back stack
     * agar pengguna tidak bisa menekan back kembali ke Dashboard.
     * Dibuat public agar bisa dipanggil juga dari ProfilFragment.
     */
    public void logout() {
        Intent intent = new Intent(Dashboard.this, Login.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

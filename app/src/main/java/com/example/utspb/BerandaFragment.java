package com.example.utspb;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.utspb.databinding.FragmentBerandaBinding;

/**
 * Fragment Beranda (Menu 1) — halaman utama dashboard.
 * Menampilkan: kartu sambutan + status, informasi akses, grid fitur, dan catatan.
 *
 * Pembeda hak akses (sesuai studi kasus):
 * - Admin : badge "Akses Penuh" + 6 fitur (semua fitur).
 * - User  : badge "Akses Terbatas" + 3 fitur saja (sebagian).
 */
public class BerandaFragment extends Fragment {

    private static final String ARG_USERNAME = "username";
    private static final String ARG_STATUS = "status";

    private FragmentBerandaBinding binding;

    public static BerandaFragment newInstance(String username, String status) {
        BerandaFragment fragment = new BerandaFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentBerandaBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String username = getArguments() != null ? getArguments().getString(ARG_USERNAME) : "-";
        String status = getArguments() != null ? getArguments().getString(ARG_STATUS) : "User";

        // Nama & status pengguna.
        binding.tvNama.setText(username);
        binding.tvStatus.setText(status);

        boolean isAdmin = "Admin".equals(status);

        if (isAdmin) {
            // ===== Tampilan untuk ADMIN =====
            binding.tvBadge.setText("Akses Penuh");
            binding.tvBadge.setBackgroundResource(R.drawable.bg_badge_gray);
            binding.tvBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.ink));

            binding.tvInfoAkses.setText(
                    "Sebagai Admin, Anda dapat mengakses semua fitur yang tersedia di aplikasi ini.");

            binding.tvNoteTitle.setText("Catatan untuk User");
            binding.tvNoteDesc.setText(
                    "Beberapa fitur tidak dapat diakses oleh User. Hubungi Admin untuk informasi lebih lanjut.");

            // 6 fitur penuh (tanpa subjudul, sesuai desain).
            tambahFitur(R.drawable.ic_group, "Kelola Pengguna", null);
            tambahFitur(R.drawable.ic_description, "Data Master", null);
            tambahFitur(R.drawable.ic_bar_chart, "Laporan", null);
            tambahFitur(R.drawable.ic_settings, "Pengaturan", null);
            tambahFitur(R.drawable.ic_notifications, "Notifikasi", null);
            tambahFitur(R.drawable.ic_help, "Bantuan", null);
        } else {
            // ===== Tampilan untuk USER =====
            binding.tvBadge.setText("Akses Terbatas");
            binding.tvBadge.setBackgroundResource(R.drawable.bg_badge_yellow);
            binding.tvBadge.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.badge_yellow_text));

            binding.tvInfoAkses.setText(
                    "Sebagai User, Anda hanya dapat mengakses beberapa fitur yang tersedia.");

            binding.tvNoteTitle.setText("Fitur Lainnya Dibatasi");
            binding.tvNoteDesc.setText(
                    "Beberapa fitur hanya dapat diakses oleh Admin. Hubungi Admin untuk informasi lebih lanjut.");

            // 3 fitur saja (dengan subjudul).
            tambahFitur(R.drawable.ic_home, "Beranda", "Lihat informasi utama");
            tambahFitur(R.drawable.ic_campaign, "Pengumuman", "Lihat pengumuman terbaru");
            tambahFitur(R.drawable.ic_person, "Profil", "Lihat profil Anda");
        }
    }

    /**
     * Membuat satu sel fitur (ikon + judul + subjudul opsional) lalu memasukkannya
     * ke dalam GridLayout 3 kolom. Setiap kolom dibuat sama lebar memakai weight.
     *
     * @param iconRes ikon fitur
     * @param judul   nama fitur
     * @param sub     subjudul (boleh null jika tidak dipakai)
     */
    private void tambahFitur(int iconRes, String judul, String sub) {
        // Inflate layout satu sel dari item_fitur.xml.
        View cell = getLayoutInflater().inflate(R.layout.item_fitur, binding.gridFitur, false);

        ((ImageView) cell.findViewById(R.id.ivFitur)).setImageResource(iconRes);
        ((TextView) cell.findViewById(R.id.tvFiturJudul)).setText(judul);

        TextView tvSub = cell.findViewById(R.id.tvFiturSub);
        if (sub != null) {
            tvSub.setText(sub);
            tvSub.setVisibility(View.VISIBLE);
        }

        // Tampilkan pesan saat fitur ditekan (placeholder aksi).
        cell.setOnClickListener(v ->
                Toast.makeText(getContext(), "Membuka: " + judul, Toast.LENGTH_SHORT).show());

        // Atur parameter grid: lebar 0 + columnWeight 1 supaya 3 kolom sama lebar.
        int margin = (int) (6 * getResources().getDisplayMetrics().density);
        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = 0;
        params.height = LinearLayout.LayoutParams.WRAP_CONTENT;
        params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1, 1f);
        params.setMargins(margin, margin, margin, margin);
        cell.setLayoutParams(params);

        binding.gridFitur.addView(cell);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

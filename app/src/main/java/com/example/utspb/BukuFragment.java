package com.example.utspb;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.utspb.databinding.FragmentBukuBinding;

/**
 * Fragment Menu 2 — daftar Pengumuman kampus.
 * Menampilkan keterangan akses yang berbeda untuk Admin dan User.
 */
public class BukuFragment extends Fragment {

    private static final String ARG_USERNAME = "username";
    private static final String ARG_STATUS = "status";

    private FragmentBukuBinding binding;

    public static BukuFragment newInstance(String username, String status) {
        BukuFragment fragment = new BukuFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentBukuBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String status = getArguments() != null ? getArguments().getString(ARG_STATUS) : "User";

        // Keterangan akses berbeda berdasarkan status.
        if ("Admin".equals(status)) {
            binding.tvInfoAkses.setText("Mode Admin: Anda dapat menambah & mengelola pengumuman.");
        } else {
            binding.tvInfoAkses.setText("Mode User: Anda hanya dapat membaca pengumuman.");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

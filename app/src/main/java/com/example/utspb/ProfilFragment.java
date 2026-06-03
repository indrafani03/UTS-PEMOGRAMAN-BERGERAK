package com.example.utspb;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.utspb.databinding.FragmentProfilBinding;

/**
 * Fragment Menu 3 — Profil pengguna.
 * Menampilkan data pengguna yang sedang login serta tombol Logout
 * (memanggil method logout() milik Dashboard).
 */
public class ProfilFragment extends Fragment {

    private static final String ARG_USERNAME = "username";
    private static final String ARG_STATUS = "status";

    private FragmentProfilBinding binding;

    public static ProfilFragment newInstance(String username, String status) {
        ProfilFragment fragment = new ProfilFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProfilBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String username = getArguments() != null ? getArguments().getString(ARG_USERNAME) : "-";
        String status = getArguments() != null ? getArguments().getString(ARG_STATUS) : "-";

        binding.tvProfilNama.setText(username);
        binding.tvProfilStatus.setText(status);
        binding.tvProfilUsername.setText("Username : " + username);
        binding.tvProfilRole.setText("Status : " + status);

        // Tombol Logout: pakai method logout() milik Dashboard.
        binding.btnLogoutProfil.setOnClickListener(v -> {
            if (getActivity() instanceof Dashboard) {
                ((Dashboard) getActivity()).logout();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

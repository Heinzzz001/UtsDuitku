package com.example.utsduitku;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {
    private TextView tvUsername;
    private Button btnLogout;
    private SharedPreferences prefs;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_profile, container, false);

        tvUsername = v.findViewById(R.id.tvUsername);
        btnLogout = v.findViewById(R.id.btnLogout);

        prefs = requireContext().getSharedPreferences("session", Context.MODE_PRIVATE);
        String username = prefs.getString("username", "User");
        tvUsername.setText(username);

        btnLogout.setOnClickListener(view -> {
            prefs.edit().clear().apply();
            startActivity(new Intent(getActivity(), MainActivity.class));
            requireActivity().finish();
        });

        return v;
    }
}